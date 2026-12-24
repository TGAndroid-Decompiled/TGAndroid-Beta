package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class rv6 implements Runnable {
    public final byte a;
    public final sv6 b;

    public rv6(sv6 sv6Var, byte b) {
        this.a = b;
        this.b = sv6Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        File externalStoragePublicDirectory;
        File file;
        int i2;
        String str;
        int i3;
        String absolutePath;
        File file2;
        byte b = this.a;
        sv6 sv6Var = this.b;
        switch (b) {
            case 0:
                sv6Var.s.a(sv6Var.n);
                return;
            case 1:
                if (!sv6Var.h) {
                    sv6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = sv6Var.w;
                k5 k5Var = sv6Var.a;
                ArrayList arrayList = sv6Var.c;
                try {
                    i = 10;
                } catch (Exception e) {
                    e = e;
                    z = true;
                }
                try {
                    if (Build.VERSION.SDK_INT >= 29) {
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            fc7 fc7Var = (fc7) arrayList.get(i4);
                            if (!sv6Var.b(fc7Var)) {
                                String str2 = fc7Var.k.attachPath;
                                TLRPC.Document I0 = fc7Var.I0();
                                TLRPC.Document document = fc7Var.m3;
                                if (document != null) {
                                    str2 = null;
                                    I0 = document;
                                }
                                String D = uf4.D(I0);
                                if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                    str2 = null;
                                }
                                if (TextUtils.isEmpty(str2)) {
                                    uf4.I(k5Var.a);
                                    TLRPC.MessageMedia q1 = fc7.q1(fc7Var);
                                    TLRPC.Document document2 = fc7Var.m3;
                                    if (document2 != null) {
                                        file2 = uf4.M(document2, null, false, true);
                                    } else {
                                        File P = uf4.P(fc7Var.k, false, true);
                                        if (q1 instanceof TLRPC.TL_messageMediaDocument) {
                                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) q1;
                                            if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                file2 = uf4.M(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                            }
                                        }
                                        file2 = P;
                                    }
                                    str2 = file2.toString();
                                }
                                File file3 = new File(str2);
                                if (!file3.exists()) {
                                    sv6Var.r = new CountDownLatch(1);
                                    bm.g3(new xo6(sv6Var, fc7Var, (byte) 10));
                                    sv6Var.r.await();
                                }
                                if (!sv6Var.f) {
                                    if (!file3.exists()) {
                                        uf4.I(k5Var.a);
                                        file3 = uf4.M(fc7Var.k, null, true, true);
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("saving file: correcting path from ");
                                        sb.append(str2);
                                        sb.append(" to ");
                                        if (file3 == null) {
                                            absolutePath = null;
                                        } else {
                                            absolutePath = file3.getAbsolutePath();
                                        }
                                        sb.append(absolutePath);
                                        zf4.b(sb.toString());
                                    }
                                    if (file3 != null && file3.exists()) {
                                        if (z2) {
                                            i3 = 3;
                                        } else {
                                            i3 = 2;
                                        }
                                        MediaController.c0(i3, file3, D);
                                        sv6Var.n++;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC);
                        } else {
                            externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                        }
                        externalStoragePublicDirectory.mkdir();
                        int size2 = arrayList.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            fc7 fc7Var2 = (fc7) arrayList.get(i5);
                            if (sv6Var.b(fc7Var2)) {
                                i2 = i;
                            } else {
                                TLRPC.Document I02 = fc7Var2.I0();
                                TLRPC.Document document3 = fc7Var2.m3;
                                if (document3 != null) {
                                    I02 = document3;
                                }
                                String D2 = uf4.D(I02);
                                File file4 = new File(externalStoragePublicDirectory, D2);
                                if (file4.exists()) {
                                    int lastIndexOf = D2.lastIndexOf(46);
                                    int i6 = 0;
                                    while (i6 < i) {
                                        if (lastIndexOf != -1) {
                                            str = D2.substring(0, lastIndexOf) + "(" + (i6 + 1) + ")" + D2.substring(lastIndexOf);
                                        } else {
                                            str = D2 + "(" + (i6 + 1) + ")";
                                        }
                                        file4 = new File(externalStoragePublicDirectory, str);
                                        if (file4.exists()) {
                                            i6++;
                                            i = 10;
                                        }
                                    }
                                }
                                if (!file4.exists()) {
                                    file4.createNewFile();
                                }
                                String str3 = fc7Var2.k.attachPath;
                                if (fc7Var2.m3 != null) {
                                    str3 = null;
                                }
                                if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                    str3 = null;
                                }
                                if (fc7Var2.m3 != null) {
                                    uf4.I(k5Var.a);
                                    file = uf4.M(fc7Var2.m3, null, false, true);
                                } else {
                                    if (str3 == null || str3.length() == 0) {
                                        uf4.I(k5Var.a);
                                        str3 = uf4.P(fc7Var2.k, false, true).toString();
                                    }
                                    file = new File(str3);
                                }
                                if (!file.exists()) {
                                    sv6Var.r = new CountDownLatch(1);
                                    i2 = 10;
                                    bm.g3(new xo6(sv6Var, fc7Var2, (byte) 10));
                                    sv6Var.r.await();
                                } else {
                                    i2 = 10;
                                }
                                if (file.exists()) {
                                    sv6Var.a(file, file4, fc7Var2.x1());
                                    sv6Var.n++;
                                }
                            }
                            i5++;
                            i = i2;
                        }
                    }
                    if (sv6Var.d.isEmpty()) {
                        bm.g3(new rv6(sv6Var, (byte) 4));
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                    zf4.g(e, z);
                    return;
                }
            case 3:
                try {
                    sv6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            default:
                de deVar = sv6Var.b;
                k5 k5Var2 = sv6Var.a;
                try {
                    if (deVar.isShowing()) {
                        deVar.dismiss();
                    } else {
                        sv6Var.h = true;
                    }
                    if (sv6Var.s != null) {
                        bm.g3(new rv6(sv6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
                int i7 = k5Var2.a;
                xw7.f(i7).n(sv6Var, 145);
                xw7.f(i7).n(sv6Var, 144);
                xw7.f(i7).n(sv6Var, 146);
                return;
        }
    }
}
