package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class qt6 implements Runnable {
    public final byte a;
    public final rt6 b;

    public qt6(rt6 rt6Var, byte b) {
        this.a = b;
        this.b = rt6Var;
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
        rt6 rt6Var = this.b;
        switch (b) {
            case 0:
                rt6Var.s.a(rt6Var.n);
                return;
            case 1:
                if (!rt6Var.h) {
                    rt6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = rt6Var.w;
                k5 k5Var = rt6Var.a;
                ArrayList arrayList = rt6Var.c;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                ca7 ca7Var = (ca7) arrayList.get(i2);
                                if (!rt6Var.b(ca7Var)) {
                                    String str2 = ca7Var.k.attachPath;
                                    TLRPC.Document F0 = ca7Var.F0();
                                    TLRPC.Document document = ca7Var.f3;
                                    if (document != null) {
                                        str2 = null;
                                        F0 = document;
                                    }
                                    String C = gf4.C(F0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        gf4.H(k5Var.a);
                                        TLRPC.MessageMedia n1 = ca7.n1(ca7Var);
                                        TLRPC.Document document2 = ca7Var.f3;
                                        if (document2 != null) {
                                            file2 = gf4.L(document2, null, false, true);
                                        } else {
                                            File O = gf4.O(ca7Var.k, false, true);
                                            if (n1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) n1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = gf4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str2 = file2.toString();
                                    }
                                    File file3 = new File(str2);
                                    if (!file3.exists()) {
                                        rt6Var.r = new CountDownLatch(1);
                                        am.f3(new jn6(rt6Var, ca7Var, (byte) 9));
                                        rt6Var.r.await();
                                    }
                                    if (!rt6Var.f) {
                                        if (!file3.exists()) {
                                            gf4.H(k5Var.a);
                                            file3 = gf4.L(ca7Var.k, null, true, true);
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
                                            lf4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            if (z2) {
                                                i = 3;
                                            } else {
                                                i = 2;
                                            }
                                            MediaController.d0(i, file3, C);
                                            rt6Var.n++;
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
                                ca7 ca7Var2 = (ca7) arrayList.get(i3);
                                if (!rt6Var.b(ca7Var2)) {
                                    TLRPC.Document F02 = ca7Var2.F0();
                                    TLRPC.Document document3 = ca7Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = gf4.C(F02);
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
                                    String str3 = ca7Var2.k.attachPath;
                                    if (ca7Var2.f3 != null) {
                                        str3 = null;
                                    }
                                    if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                        str3 = null;
                                    }
                                    if (ca7Var2.f3 != null) {
                                        gf4.H(k5Var.a);
                                        file = gf4.L(ca7Var2.f3, null, false, true);
                                    } else {
                                        if (str3 == null || str3.length() == 0) {
                                            gf4.H(k5Var.a);
                                            str3 = gf4.O(ca7Var2.k, false, true).toString();
                                        }
                                        file = new File(str3);
                                    }
                                    if (!file.exists()) {
                                        rt6Var.r = new CountDownLatch(1);
                                        am.f3(new jn6(rt6Var, ca7Var2, (byte) 9));
                                        rt6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        rt6Var.a(file, file4, ca7Var2.u1());
                                        rt6Var.n++;
                                    }
                                }
                            }
                        }
                        if (rt6Var.d.isEmpty()) {
                            am.f3(new qt6(rt6Var, (byte) 4));
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        lf4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    rt6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
            default:
                ce ceVar = rt6Var.b;
                k5 k5Var2 = rt6Var.a;
                try {
                    if (ceVar.isShowing()) {
                        ceVar.dismiss();
                    } else {
                        rt6Var.h = true;
                    }
                    if (rt6Var.s != null) {
                        am.f3(new qt6(rt6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    lf4.g(e4, true);
                }
                int i5 = k5Var2.a;
                ru7.f(i5).n(rt6Var, 145);
                ru7.f(i5).n(rt6Var, 144);
                ru7.f(i5).n(rt6Var, 146);
                return;
        }
    }
}
