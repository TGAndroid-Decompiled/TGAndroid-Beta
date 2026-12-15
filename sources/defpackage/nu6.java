package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class nu6 implements Runnable {
    public final byte a;
    public final ou6 b;

    public nu6(ou6 ou6Var, byte b) {
        this.a = b;
        this.b = ou6Var;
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
        ou6 ou6Var = this.b;
        switch (b) {
            case 0:
                ou6Var.s.a(ou6Var.n);
                return;
            case 1:
                if (!ou6Var.h) {
                    ou6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = ou6Var.w;
                k5 k5Var = ou6Var.a;
                ArrayList arrayList = ou6Var.c;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                ab7 ab7Var = (ab7) arrayList.get(i2);
                                if (!ou6Var.b(ab7Var)) {
                                    String str2 = ab7Var.k.attachPath;
                                    TLRPC.Document F0 = ab7Var.F0();
                                    TLRPC.Document document = ab7Var.g3;
                                    if (document != null) {
                                        str2 = null;
                                        F0 = document;
                                    }
                                    String C = wf4.C(F0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        wf4.H(k5Var.a);
                                        TLRPC.MessageMedia n1 = ab7.n1(ab7Var);
                                        TLRPC.Document document2 = ab7Var.g3;
                                        if (document2 != null) {
                                            file2 = wf4.L(document2, null, false, true);
                                        } else {
                                            File O = wf4.O(ab7Var.k, false, true);
                                            if (n1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) n1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = wf4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str2 = file2.toString();
                                    }
                                    File file3 = new File(str2);
                                    if (!file3.exists()) {
                                        ou6Var.r = new CountDownLatch(1);
                                        bm.f3(new no6(ou6Var, ab7Var, (byte) 8));
                                        ou6Var.r.await();
                                    }
                                    if (!ou6Var.f) {
                                        if (!file3.exists()) {
                                            wf4.H(k5Var.a);
                                            file3 = wf4.L(ab7Var.k, null, true, true);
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
                                            bg4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            if (z2) {
                                                i = 3;
                                            } else {
                                                i = 2;
                                            }
                                            MediaController.c0(i, file3, C);
                                            ou6Var.n++;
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
                                ab7 ab7Var2 = (ab7) arrayList.get(i3);
                                if (!ou6Var.b(ab7Var2)) {
                                    TLRPC.Document F02 = ab7Var2.F0();
                                    TLRPC.Document document3 = ab7Var2.g3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = wf4.C(F02);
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
                                    String str3 = ab7Var2.k.attachPath;
                                    if (ab7Var2.g3 != null) {
                                        str3 = null;
                                    }
                                    if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                        str3 = null;
                                    }
                                    if (ab7Var2.g3 != null) {
                                        wf4.H(k5Var.a);
                                        file = wf4.L(ab7Var2.g3, null, false, true);
                                    } else {
                                        if (str3 == null || str3.length() == 0) {
                                            wf4.H(k5Var.a);
                                            str3 = wf4.O(ab7Var2.k, false, true).toString();
                                        }
                                        file = new File(str3);
                                    }
                                    if (!file.exists()) {
                                        ou6Var.r = new CountDownLatch(1);
                                        bm.f3(new no6(ou6Var, ab7Var2, (byte) 8));
                                        ou6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        ou6Var.a(file, file4, ab7Var2.u1());
                                        ou6Var.n++;
                                    }
                                }
                            }
                        }
                        if (ou6Var.d.isEmpty()) {
                            bm.f3(new nu6(ou6Var, (byte) 4));
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        bg4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    ou6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                    return;
                }
            default:
                de deVar = ou6Var.b;
                k5 k5Var2 = ou6Var.a;
                try {
                    if (deVar.isShowing()) {
                        deVar.dismiss();
                    } else {
                        ou6Var.h = true;
                    }
                    if (ou6Var.s != null) {
                        bm.f3(new nu6(ou6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    bg4.g(e4, true);
                }
                int i5 = k5Var2.a;
                rv7.f(i5).n(ou6Var, 145);
                rv7.f(i5).n(ou6Var, 144);
                rv7.f(i5).n(ou6Var, 146);
                return;
        }
    }
}
