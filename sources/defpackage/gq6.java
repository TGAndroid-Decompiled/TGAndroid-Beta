package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class gq6 implements Runnable {
    public final byte a;
    public final hq6 b;

    public gq6(hq6 hq6Var, byte b) {
        this.a = b;
        this.b = hq6Var;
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
        hq6 hq6Var = this.b;
        switch (b) {
            case 0:
                hq6Var.s.a(hq6Var.n);
                return;
            case 1:
                if (!hq6Var.h) {
                    hq6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = hq6Var.w;
                k5 k5Var = hq6Var.a;
                ArrayList arrayList = hq6Var.c;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                s67 s67Var = (s67) arrayList.get(i2);
                                if (!hq6Var.b(s67Var)) {
                                    String str2 = s67Var.k.attachPath;
                                    TLRPC.Document F0 = s67Var.F0();
                                    TLRPC.Document document = s67Var.f3;
                                    if (document != null) {
                                        str2 = null;
                                        F0 = document;
                                    }
                                    String B = ad4.B(F0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        ad4.G(k5Var.a);
                                        TLRPC.MessageMedia m1 = s67.m1(s67Var);
                                        TLRPC.Document document2 = s67Var.f3;
                                        if (document2 != null) {
                                            file2 = ad4.J(document2, null, false, true);
                                        } else {
                                            File M = ad4.M(s67Var.k, false, true);
                                            if (m1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) m1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = ad4.J(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = M;
                                        }
                                        str2 = file2.toString();
                                    }
                                    File file3 = new File(str2);
                                    if (!file3.exists()) {
                                        hq6Var.r = new CountDownLatch(1);
                                        hm.c3(new mp6(hq6Var, s67Var, (byte) 5));
                                        hq6Var.r.await();
                                    }
                                    if (!hq6Var.f) {
                                        if (!file3.exists()) {
                                            ad4.G(k5Var.a);
                                            file3 = ad4.J(s67Var.k, null, true, true);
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
                                            fd4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            if (z2) {
                                                i = 3;
                                            } else {
                                                i = 2;
                                            }
                                            MediaController.h0(i, file3, B);
                                            hq6Var.n++;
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
                                s67 s67Var2 = (s67) arrayList.get(i3);
                                if (!hq6Var.b(s67Var2)) {
                                    TLRPC.Document F02 = s67Var2.F0();
                                    TLRPC.Document document3 = s67Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String B2 = ad4.B(F02);
                                    File file4 = new File(externalStoragePublicDirectory, B2);
                                    if (file4.exists()) {
                                        int lastIndexOf = B2.lastIndexOf(46);
                                        for (int i4 = 0; i4 < 10; i4++) {
                                            if (lastIndexOf != -1) {
                                                str = B2.substring(0, lastIndexOf) + "(" + (i4 + 1) + ")" + B2.substring(lastIndexOf);
                                            } else {
                                                str = B2 + "(" + (i4 + 1) + ")";
                                            }
                                            file4 = new File(externalStoragePublicDirectory, str);
                                            if (file4.exists()) {
                                            }
                                        }
                                    }
                                    if (!file4.exists()) {
                                        file4.createNewFile();
                                    }
                                    String str3 = s67Var2.k.attachPath;
                                    if (s67Var2.f3 != null) {
                                        str3 = null;
                                    }
                                    if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                        str3 = null;
                                    }
                                    if (s67Var2.f3 != null) {
                                        ad4.G(k5Var.a);
                                        file = ad4.J(s67Var2.f3, null, false, true);
                                    } else {
                                        if (str3 == null || str3.length() == 0) {
                                            ad4.G(k5Var.a);
                                            str3 = ad4.M(s67Var2.k, false, true).toString();
                                        }
                                        file = new File(str3);
                                    }
                                    if (!file.exists()) {
                                        hq6Var.r = new CountDownLatch(1);
                                        hm.c3(new mp6(hq6Var, s67Var2, (byte) 5));
                                        hq6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        hq6Var.a(file, file4, s67Var2.t1());
                                        hq6Var.n++;
                                    }
                                }
                            }
                        }
                        if (hq6Var.d.isEmpty()) {
                            hm.c3(new gq6(hq6Var, (byte) 4));
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        fd4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    hq6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
            default:
                ie ieVar = hq6Var.b;
                k5 k5Var2 = hq6Var.a;
                try {
                    if (ieVar.isShowing()) {
                        ieVar.dismiss();
                    } else {
                        hq6Var.h = true;
                    }
                    if (hq6Var.s != null) {
                        hm.c3(new gq6(hq6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    fd4.g(e4, true);
                }
                int i5 = k5Var2.a;
                op7.f(i5).n(hq6Var, 143);
                op7.f(i5).n(hq6Var, 142);
                op7.f(i5).n(hq6Var, 144);
                return;
        }
    }
}
