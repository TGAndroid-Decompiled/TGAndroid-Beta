package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class cu6 implements Runnable {
    public final byte a;
    public final du6 b;

    public cu6(du6 du6Var, byte b) {
        this.a = b;
        this.b = du6Var;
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
        du6 du6Var = this.b;
        switch (b) {
            case 0:
                du6Var.s.a(du6Var.n);
                return;
            case 1:
                if (!du6Var.h) {
                    du6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = du6Var.w;
                k5 k5Var = du6Var.a;
                ArrayList arrayList = du6Var.c;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                pa7 pa7Var = (pa7) arrayList.get(i2);
                                if (!du6Var.b(pa7Var)) {
                                    String str2 = pa7Var.k.attachPath;
                                    TLRPC.Document F0 = pa7Var.F0();
                                    TLRPC.Document document = pa7Var.f3;
                                    if (document != null) {
                                        str2 = null;
                                        F0 = document;
                                    }
                                    String C = hf4.C(F0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        hf4.H(k5Var.a);
                                        TLRPC.MessageMedia n1 = pa7.n1(pa7Var);
                                        TLRPC.Document document2 = pa7Var.f3;
                                        if (document2 != null) {
                                            file2 = hf4.L(document2, null, false, true);
                                        } else {
                                            File O = hf4.O(pa7Var.k, false, true);
                                            if (n1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) n1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = hf4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str2 = file2.toString();
                                    }
                                    File file3 = new File(str2);
                                    if (!file3.exists()) {
                                        du6Var.r = new CountDownLatch(1);
                                        bm.f3(new qn6(du6Var, pa7Var, (byte) 9));
                                        du6Var.r.await();
                                    }
                                    if (!du6Var.f) {
                                        if (!file3.exists()) {
                                            hf4.H(k5Var.a);
                                            file3 = hf4.L(pa7Var.k, null, true, true);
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
                                            mf4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            if (z2) {
                                                i = 3;
                                            } else {
                                                i = 2;
                                            }
                                            MediaController.h0(i, file3, C);
                                            du6Var.n++;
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
                                pa7 pa7Var2 = (pa7) arrayList.get(i3);
                                if (!du6Var.b(pa7Var2)) {
                                    TLRPC.Document F02 = pa7Var2.F0();
                                    TLRPC.Document document3 = pa7Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = hf4.C(F02);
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
                                    String str3 = pa7Var2.k.attachPath;
                                    if (pa7Var2.f3 != null) {
                                        str3 = null;
                                    }
                                    if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                        str3 = null;
                                    }
                                    if (pa7Var2.f3 != null) {
                                        hf4.H(k5Var.a);
                                        file = hf4.L(pa7Var2.f3, null, false, true);
                                    } else {
                                        if (str3 == null || str3.length() == 0) {
                                            hf4.H(k5Var.a);
                                            str3 = hf4.O(pa7Var2.k, false, true).toString();
                                        }
                                        file = new File(str3);
                                    }
                                    if (!file.exists()) {
                                        du6Var.r = new CountDownLatch(1);
                                        bm.f3(new qn6(du6Var, pa7Var2, (byte) 9));
                                        du6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        du6Var.a(file, file4, pa7Var2.u1());
                                        du6Var.n++;
                                    }
                                }
                            }
                        }
                        if (du6Var.d.isEmpty()) {
                            bm.f3(new cu6(du6Var, (byte) 4));
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        mf4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    du6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
            default:
                de deVar = du6Var.b;
                k5 k5Var2 = du6Var.a;
                try {
                    if (deVar.isShowing()) {
                        deVar.dismiss();
                    } else {
                        du6Var.h = true;
                    }
                    if (du6Var.s != null) {
                        bm.f3(new cu6(du6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    mf4.g(e4, true);
                }
                int i5 = k5Var2.a;
                dv7.f(i5).n(du6Var, 145);
                dv7.f(i5).n(du6Var, 144);
                dv7.f(i5).n(du6Var, 146);
                return;
        }
    }
}
