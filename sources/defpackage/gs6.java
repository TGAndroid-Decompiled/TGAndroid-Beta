package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class gs6 implements Runnable {
    public final byte a;
    public final hs6 b;

    public gs6(hs6 hs6Var, byte b) {
        this.a = b;
        this.b = hs6Var;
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
        hs6 hs6Var = this.b;
        switch (b) {
            case 0:
                hs6Var.s.a(hs6Var.n);
                return;
            case 1:
                if (!hs6Var.h) {
                    hs6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = hs6Var.w;
                k5 k5Var = hs6Var.a;
                ArrayList arrayList = hs6Var.c;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                t87 t87Var = (t87) arrayList.get(i2);
                                if (!hs6Var.b(t87Var)) {
                                    String str2 = t87Var.k.attachPath;
                                    TLRPC.Document F0 = t87Var.F0();
                                    TLRPC.Document document = t87Var.f3;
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
                                        TLRPC.MessageMedia m1 = t87.m1(t87Var);
                                        TLRPC.Document document2 = t87Var.f3;
                                        if (document2 != null) {
                                            file2 = qe4.L(document2, null, false, true);
                                        } else {
                                            File O = qe4.O(t87Var.k, false, true);
                                            if (m1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) m1;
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
                                        hs6Var.r = new CountDownLatch(1);
                                        ol.d3(new mr6(hs6Var, t87Var, (byte) 4));
                                        hs6Var.r.await();
                                    }
                                    if (!hs6Var.f) {
                                        if (!file3.exists()) {
                                            qe4.H(k5Var.a);
                                            file3 = qe4.L(t87Var.k, null, true, true);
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
                                            MediaController.g0(i, file3, C);
                                            hs6Var.n++;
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
                                t87 t87Var2 = (t87) arrayList.get(i3);
                                if (!hs6Var.b(t87Var2)) {
                                    TLRPC.Document F02 = t87Var2.F0();
                                    TLRPC.Document document3 = t87Var2.f3;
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
                                    String str3 = t87Var2.k.attachPath;
                                    if (t87Var2.f3 != null) {
                                        str3 = null;
                                    }
                                    if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                        str3 = null;
                                    }
                                    if (t87Var2.f3 != null) {
                                        qe4.H(k5Var.a);
                                        file = qe4.L(t87Var2.f3, null, false, true);
                                    } else {
                                        if (str3 == null || str3.length() == 0) {
                                            qe4.H(k5Var.a);
                                            str3 = qe4.O(t87Var2.k, false, true).toString();
                                        }
                                        file = new File(str3);
                                    }
                                    if (!file.exists()) {
                                        hs6Var.r = new CountDownLatch(1);
                                        ol.d3(new mr6(hs6Var, t87Var2, (byte) 4));
                                        hs6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        hs6Var.a(file, file4, t87Var2.t1());
                                        hs6Var.n++;
                                    }
                                }
                            }
                        }
                        if (hs6Var.d.isEmpty()) {
                            ol.d3(new gs6(hs6Var, (byte) 4));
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
                    hs6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
            default:
                pd pdVar = hs6Var.b;
                k5 k5Var2 = hs6Var.a;
                try {
                    if (pdVar.isShowing()) {
                        pdVar.dismiss();
                    } else {
                        hs6Var.h = true;
                    }
                    if (hs6Var.s != null) {
                        ol.d3(new gs6(hs6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    ve4.g(e4, true);
                }
                int i5 = k5Var2.a;
                es7.f(i5).n(hs6Var, 143);
                es7.f(i5).n(hs6Var, 142);
                es7.f(i5).n(hs6Var, 144);
                return;
        }
    }
}
