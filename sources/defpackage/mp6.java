package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class mp6 implements Runnable {
    public final byte a;
    public final np6 b;

    public mp6(np6 np6Var, byte b) {
        this.a = b;
        this.b = np6Var;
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
        np6 np6Var = this.b;
        switch (b) {
            case 0:
                np6Var.s.a(np6Var.n);
                return;
            case 1:
                if (!np6Var.h) {
                    np6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = np6Var.w;
                k5 k5Var = np6Var.a;
                ArrayList arrayList = np6Var.c;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                y57 y57Var = (y57) arrayList.get(i2);
                                if (!np6Var.b(y57Var)) {
                                    String str2 = y57Var.k.attachPath;
                                    TLRPC.Document F0 = y57Var.F0();
                                    TLRPC.Document document = y57Var.f3;
                                    if (document != null) {
                                        str2 = null;
                                        F0 = document;
                                    }
                                    String C = tc4.C(F0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        tc4.H(k5Var.a);
                                        TLRPC.MessageMedia m1 = y57.m1(y57Var);
                                        TLRPC.Document document2 = y57Var.f3;
                                        if (document2 != null) {
                                            file2 = tc4.K(document2, null, false, true);
                                        } else {
                                            File N = tc4.N(y57Var.k, false, true);
                                            if (m1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) m1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = tc4.K(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = N;
                                        }
                                        str2 = file2.toString();
                                    }
                                    File file3 = new File(str2);
                                    if (!file3.exists()) {
                                        np6Var.r = new CountDownLatch(1);
                                        gl.d3(new ro6(np6Var, y57Var, (byte) 4));
                                        np6Var.r.await();
                                    }
                                    if (!np6Var.f) {
                                        if (!file3.exists()) {
                                            tc4.H(k5Var.a);
                                            file3 = tc4.K(y57Var.k, null, true, true);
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
                                            yc4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            if (z2) {
                                                i = 3;
                                            } else {
                                                i = 2;
                                            }
                                            MediaController.i0(i, file3, C);
                                            np6Var.n++;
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
                                y57 y57Var2 = (y57) arrayList.get(i3);
                                if (!np6Var.b(y57Var2)) {
                                    TLRPC.Document F02 = y57Var2.F0();
                                    TLRPC.Document document3 = y57Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = tc4.C(F02);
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
                                    String str3 = y57Var2.k.attachPath;
                                    if (y57Var2.f3 != null) {
                                        str3 = null;
                                    }
                                    if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                        str3 = null;
                                    }
                                    if (y57Var2.f3 != null) {
                                        tc4.H(k5Var.a);
                                        file = tc4.K(y57Var2.f3, null, false, true);
                                    } else {
                                        if (str3 == null || str3.length() == 0) {
                                            tc4.H(k5Var.a);
                                            str3 = tc4.N(y57Var2.k, false, true).toString();
                                        }
                                        file = new File(str3);
                                    }
                                    if (!file.exists()) {
                                        np6Var.r = new CountDownLatch(1);
                                        gl.d3(new ro6(np6Var, y57Var2, (byte) 4));
                                        np6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        np6Var.a(file, file4, y57Var2.t1());
                                        np6Var.n++;
                                    }
                                }
                            }
                        }
                        if (np6Var.d.isEmpty()) {
                            gl.d3(new mp6(np6Var, (byte) 4));
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        yc4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    np6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    return;
                }
            default:
                hd hdVar = np6Var.b;
                k5 k5Var2 = np6Var.a;
                try {
                    if (hdVar.isShowing()) {
                        hdVar.dismiss();
                    } else {
                        np6Var.h = true;
                    }
                    if (np6Var.s != null) {
                        gl.d3(new mp6(np6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    yc4.g(e4, true);
                }
                int i5 = k5Var2.a;
                ep7.f(i5).n(np6Var, 143);
                ep7.f(i5).n(np6Var, 142);
                ep7.f(i5).n(np6Var, 144);
                return;
        }
    }
}
