package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class lu6 implements Runnable {
    public final byte a;
    public final mu6 b;

    public lu6(mu6 mu6Var, byte b) {
        this.a = b;
        this.b = mu6Var;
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
        mu6 mu6Var = this.b;
        switch (b) {
            case 0:
                mu6Var.s.a(mu6Var.n);
                return;
            case 1:
                if (!mu6Var.h) {
                    mu6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = mu6Var.w;
                k5 k5Var = mu6Var.a;
                ArrayList arrayList = mu6Var.c;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                xa7 xa7Var = (xa7) arrayList.get(i2);
                                if (!mu6Var.b(xa7Var)) {
                                    String str2 = xa7Var.k.attachPath;
                                    TLRPC.Document F0 = xa7Var.F0();
                                    TLRPC.Document document = xa7Var.g3;
                                    if (document != null) {
                                        str2 = null;
                                        F0 = document;
                                    }
                                    String C = uf4.C(F0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        uf4.H(k5Var.a);
                                        TLRPC.MessageMedia n1 = xa7.n1(xa7Var);
                                        TLRPC.Document document2 = xa7Var.g3;
                                        if (document2 != null) {
                                            file2 = uf4.L(document2, null, false, true);
                                        } else {
                                            File O = uf4.O(xa7Var.k, false, true);
                                            if (n1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) n1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = uf4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str2 = file2.toString();
                                    }
                                    File file3 = new File(str2);
                                    if (!file3.exists()) {
                                        mu6Var.r = new CountDownLatch(1);
                                        bm.f3(new lo6(mu6Var, xa7Var, (byte) 8));
                                        mu6Var.r.await();
                                    }
                                    if (!mu6Var.f) {
                                        if (!file3.exists()) {
                                            uf4.H(k5Var.a);
                                            file3 = uf4.L(xa7Var.k, null, true, true);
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
                                                i = 3;
                                            } else {
                                                i = 2;
                                            }
                                            MediaController.c0(i, file3, C);
                                            mu6Var.n++;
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
                                xa7 xa7Var2 = (xa7) arrayList.get(i3);
                                if (!mu6Var.b(xa7Var2)) {
                                    TLRPC.Document F02 = xa7Var2.F0();
                                    TLRPC.Document document3 = xa7Var2.g3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = uf4.C(F02);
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
                                    String str3 = xa7Var2.k.attachPath;
                                    if (xa7Var2.g3 != null) {
                                        str3 = null;
                                    }
                                    if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                        str3 = null;
                                    }
                                    if (xa7Var2.g3 != null) {
                                        uf4.H(k5Var.a);
                                        file = uf4.L(xa7Var2.g3, null, false, true);
                                    } else {
                                        if (str3 == null || str3.length() == 0) {
                                            uf4.H(k5Var.a);
                                            str3 = uf4.O(xa7Var2.k, false, true).toString();
                                        }
                                        file = new File(str3);
                                    }
                                    if (!file.exists()) {
                                        mu6Var.r = new CountDownLatch(1);
                                        bm.f3(new lo6(mu6Var, xa7Var2, (byte) 8));
                                        mu6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        mu6Var.a(file, file4, xa7Var2.u1());
                                        mu6Var.n++;
                                    }
                                }
                            }
                        }
                        if (mu6Var.d.isEmpty()) {
                            bm.f3(new lu6(mu6Var, (byte) 4));
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        zf4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    mu6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            default:
                de deVar = mu6Var.b;
                k5 k5Var2 = mu6Var.a;
                try {
                    if (deVar.isShowing()) {
                        deVar.dismiss();
                    } else {
                        mu6Var.h = true;
                    }
                    if (mu6Var.s != null) {
                        bm.f3(new lu6(mu6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
                int i5 = k5Var2.a;
                ov7.f(i5).n(mu6Var, 145);
                ov7.f(i5).n(mu6Var, 144);
                ov7.f(i5).n(mu6Var, 146);
                return;
        }
    }
}
