package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class qu6 implements Runnable {
    public final byte a;
    public final ru6 b;

    public qu6(ru6 ru6Var, byte b) {
        this.a = b;
        this.b = ru6Var;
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
        ru6 ru6Var = this.b;
        switch (b) {
            case 0:
                ru6Var.s.a(ru6Var.n);
                return;
            case 1:
                if (!ru6Var.h) {
                    ru6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = ru6Var.w;
                k5 k5Var = ru6Var.a;
                ArrayList arrayList = ru6Var.c;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                db7 db7Var = (db7) arrayList.get(i2);
                                if (!ru6Var.b(db7Var)) {
                                    String str2 = db7Var.k.attachPath;
                                    TLRPC.Document F0 = db7Var.F0();
                                    TLRPC.Document document = db7Var.g3;
                                    if (document != null) {
                                        str2 = null;
                                        F0 = document;
                                    }
                                    String C = xf4.C(F0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        xf4.H(k5Var.a);
                                        TLRPC.MessageMedia n1 = db7.n1(db7Var);
                                        TLRPC.Document document2 = db7Var.g3;
                                        if (document2 != null) {
                                            file2 = xf4.L(document2, null, false, true);
                                        } else {
                                            File O = xf4.O(db7Var.k, false, true);
                                            if (n1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) n1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = xf4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str2 = file2.toString();
                                    }
                                    File file3 = new File(str2);
                                    if (!file3.exists()) {
                                        ru6Var.r = new CountDownLatch(1);
                                        bm.f3(new qo6(ru6Var, db7Var, (byte) 8));
                                        ru6Var.r.await();
                                    }
                                    if (!ru6Var.f) {
                                        if (!file3.exists()) {
                                            xf4.H(k5Var.a);
                                            file3 = xf4.L(db7Var.k, null, true, true);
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
                                            cg4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            if (z2) {
                                                i = 3;
                                            } else {
                                                i = 2;
                                            }
                                            MediaController.c0(i, file3, C);
                                            ru6Var.n++;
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
                                db7 db7Var2 = (db7) arrayList.get(i3);
                                if (!ru6Var.b(db7Var2)) {
                                    TLRPC.Document F02 = db7Var2.F0();
                                    TLRPC.Document document3 = db7Var2.g3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = xf4.C(F02);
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
                                    String str3 = db7Var2.k.attachPath;
                                    if (db7Var2.g3 != null) {
                                        str3 = null;
                                    }
                                    if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                        str3 = null;
                                    }
                                    if (db7Var2.g3 != null) {
                                        xf4.H(k5Var.a);
                                        file = xf4.L(db7Var2.g3, null, false, true);
                                    } else {
                                        if (str3 == null || str3.length() == 0) {
                                            xf4.H(k5Var.a);
                                            str3 = xf4.O(db7Var2.k, false, true).toString();
                                        }
                                        file = new File(str3);
                                    }
                                    if (!file.exists()) {
                                        ru6Var.r = new CountDownLatch(1);
                                        bm.f3(new qo6(ru6Var, db7Var2, (byte) 8));
                                        ru6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        ru6Var.a(file, file4, db7Var2.u1());
                                        ru6Var.n++;
                                    }
                                }
                            }
                        }
                        if (ru6Var.d.isEmpty()) {
                            bm.f3(new qu6(ru6Var, (byte) 4));
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        cg4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    ru6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            default:
                de deVar = ru6Var.b;
                k5 k5Var2 = ru6Var.a;
                try {
                    if (deVar.isShowing()) {
                        deVar.dismiss();
                    } else {
                        ru6Var.h = true;
                    }
                    if (ru6Var.s != null) {
                        bm.f3(new qu6(ru6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
                int i5 = k5Var2.a;
                uv7.f(i5).n(ru6Var, 145);
                uv7.f(i5).n(ru6Var, 144);
                uv7.f(i5).n(ru6Var, 146);
                return;
        }
    }
}
