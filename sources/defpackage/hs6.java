package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class hs6 implements Runnable {
    public final byte a;
    public final is6 b;

    public hs6(is6 is6Var, byte b) {
        this.a = b;
        this.b = is6Var;
    }

    @Override
    public final void run() {
        boolean z;
        File externalStoragePublicDirectory;
        File file;
        String str;
        int i;
        String absolutePath;
        File file2;
        byte b = this.a;
        is6 is6Var = this.b;
        switch (b) {
            case 0:
                is6Var.s.a(is6Var.n);
                return;
            case 1:
                if (!is6Var.h) {
                    is6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = is6Var.w;
                k5 k5Var = is6Var.a;
                ArrayList arrayList = is6Var.c;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                u87 u87Var = (u87) arrayList.get(i2);
                                if (!is6Var.b(u87Var)) {
                                    String str2 = u87Var.k.attachPath;
                                    TLRPC.Document F0 = u87Var.F0();
                                    TLRPC.Document document = u87Var.f3;
                                    if (document != null) {
                                        str2 = null;
                                        F0 = document;
                                    }
                                    String C = qe4.C(F0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        qe4.H(k5Var.a);
                                        TLRPC.MessageMedia n1 = u87.n1(u87Var);
                                        TLRPC.Document document2 = u87Var.f3;
                                        if (document2 != null) {
                                            file2 = qe4.L(document2, null, false, true);
                                        } else {
                                            File O = qe4.O(u87Var.k, false, true);
                                            if (n1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) n1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = qe4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str2 = file2.toString();
                                    }
                                    File file3 = new File(str2);
                                    if (!file3.exists()) {
                                        is6Var.r = new CountDownLatch(1);
                                        pl.e3(new nr6(is6Var, u87Var, (byte) 4));
                                        is6Var.r.await();
                                    }
                                    if (!is6Var.f) {
                                        if (!file3.exists()) {
                                            qe4.H(k5Var.a);
                                            file3 = qe4.L(u87Var.k, null, true, true);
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
                                            ve4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            if (z2) {
                                                i = 3;
                                            } else {
                                                i = 2;
                                            }
                                            MediaController.h0(i, file3, C);
                                            is6Var.n++;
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
                            for (int i3 = 0; i3 < size2; i3++) {
                                u87 u87Var2 = (u87) arrayList.get(i3);
                                if (!is6Var.b(u87Var2)) {
                                    TLRPC.Document F02 = u87Var2.F0();
                                    TLRPC.Document document3 = u87Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = qe4.C(F02);
                                    File file4 = new File(externalStoragePublicDirectory, C2);
                                    if (file4.exists()) {
                                        int lastIndexOf = C2.lastIndexOf(46);
                                        for (int i4 = 0; i4 < 10; i4++) {
                                            if (lastIndexOf != -1) {
                                                str = C2.substring(0, lastIndexOf) + "(" + (i4 + 1) + ")" + C2.substring(lastIndexOf);
                                            } else {
                                                str = C2 + "(" + (i4 + 1) + ")";
                                            }
                                            file4 = new File(externalStoragePublicDirectory, str);
                                            if (file4.exists()) {
                                            }
                                        }
                                    }
                                    if (!file4.exists()) {
                                        file4.createNewFile();
                                    }
                                    String str3 = u87Var2.k.attachPath;
                                    if (u87Var2.f3 != null) {
                                        str3 = null;
                                    }
                                    if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                        str3 = null;
                                    }
                                    if (u87Var2.f3 != null) {
                                        qe4.H(k5Var.a);
                                        file = qe4.L(u87Var2.f3, null, false, true);
                                    } else {
                                        if (str3 == null || str3.length() == 0) {
                                            qe4.H(k5Var.a);
                                            str3 = qe4.O(u87Var2.k, false, true).toString();
                                        }
                                        file = new File(str3);
                                    }
                                    if (!file.exists()) {
                                        is6Var.r = new CountDownLatch(1);
                                        pl.e3(new nr6(is6Var, u87Var2, (byte) 4));
                                        is6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        is6Var.a(file, file4, u87Var2.u1());
                                        is6Var.n++;
                                    }
                                }
                            }
                        }
                        if (is6Var.d.isEmpty()) {
                            pl.e3(new hs6(is6Var, (byte) 4));
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        ve4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    is6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
            default:
                qd qdVar = is6Var.b;
                k5 k5Var2 = is6Var.a;
                try {
                    if (qdVar.isShowing()) {
                        qdVar.dismiss();
                    } else {
                        is6Var.h = true;
                    }
                    if (is6Var.s != null) {
                        pl.e3(new hs6(is6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    ve4.g(e4, true);
                }
                int i5 = k5Var2.a;
                es7.f(i5).n(is6Var, 143);
                es7.f(i5).n(is6Var, 142);
                es7.f(i5).n(is6Var, 144);
                return;
        }
    }
}
