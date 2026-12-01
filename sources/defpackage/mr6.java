package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class mr6 implements Runnable {
    public final byte a;
    public final nr6 b;

    public mr6(nr6 nr6Var, byte b) {
        this.a = b;
        this.b = nr6Var;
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
        nr6 nr6Var = this.b;
        switch (b) {
            case 0:
                nr6Var.s.a(nr6Var.n);
                return;
            case 1:
                if (!nr6Var.h) {
                    nr6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = nr6Var.w;
                k5 k5Var = nr6Var.a;
                ArrayList arrayList = nr6Var.c;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                z77 z77Var = (z77) arrayList.get(i2);
                                if (!nr6Var.b(z77Var)) {
                                    String str2 = z77Var.k.attachPath;
                                    TLRPC.Document F0 = z77Var.F0();
                                    TLRPC.Document document = z77Var.f3;
                                    if (document != null) {
                                        str2 = null;
                                        F0 = document;
                                    }
                                    String C = ud4.C(F0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        ud4.H(k5Var.a);
                                        TLRPC.MessageMedia m1 = z77.m1(z77Var);
                                        TLRPC.Document document2 = z77Var.f3;
                                        if (document2 != null) {
                                            file2 = ud4.L(document2, null, false, true);
                                        } else {
                                            File O = ud4.O(z77Var.k, false, true);
                                            if (m1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) m1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = ud4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str2 = file2.toString();
                                    }
                                    File file3 = new File(str2);
                                    if (!file3.exists()) {
                                        nr6Var.r = new CountDownLatch(1);
                                        gl.d3(new sq6(nr6Var, z77Var, (byte) 4));
                                        nr6Var.r.await();
                                    }
                                    if (!nr6Var.f) {
                                        if (!file3.exists()) {
                                            ud4.H(k5Var.a);
                                            file3 = ud4.L(z77Var.k, null, true, true);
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
                                            zd4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            if (z2) {
                                                i = 3;
                                            } else {
                                                i = 2;
                                            }
                                            MediaController.h0(i, file3, C);
                                            nr6Var.n++;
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
                                z77 z77Var2 = (z77) arrayList.get(i3);
                                if (!nr6Var.b(z77Var2)) {
                                    TLRPC.Document F02 = z77Var2.F0();
                                    TLRPC.Document document3 = z77Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = ud4.C(F02);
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
                                    String str3 = z77Var2.k.attachPath;
                                    if (z77Var2.f3 != null) {
                                        str3 = null;
                                    }
                                    if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                        str3 = null;
                                    }
                                    if (z77Var2.f3 != null) {
                                        ud4.H(k5Var.a);
                                        file = ud4.L(z77Var2.f3, null, false, true);
                                    } else {
                                        if (str3 == null || str3.length() == 0) {
                                            ud4.H(k5Var.a);
                                            str3 = ud4.O(z77Var2.k, false, true).toString();
                                        }
                                        file = new File(str3);
                                    }
                                    if (!file.exists()) {
                                        nr6Var.r = new CountDownLatch(1);
                                        gl.d3(new sq6(nr6Var, z77Var2, (byte) 4));
                                        nr6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        nr6Var.a(file, file4, z77Var2.t1());
                                        nr6Var.n++;
                                    }
                                }
                            }
                        }
                        if (nr6Var.d.isEmpty()) {
                            gl.d3(new mr6(nr6Var, (byte) 4));
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        zd4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    nr6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
            default:
                hd hdVar = nr6Var.b;
                k5 k5Var2 = nr6Var.a;
                try {
                    if (hdVar.isShowing()) {
                        hdVar.dismiss();
                    } else {
                        nr6Var.h = true;
                    }
                    if (nr6Var.s != null) {
                        gl.d3(new mr6(nr6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    zd4.g(e4, true);
                }
                int i5 = k5Var2.a;
                or7.f(i5).n(nr6Var, 143);
                or7.f(i5).n(nr6Var, 142);
                or7.f(i5).n(nr6Var, 144);
                return;
        }
    }
}
