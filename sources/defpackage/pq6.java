package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class pq6 implements Runnable {
    public final byte a;
    public final qq6 b;

    public pq6(qq6 qq6Var, byte b) {
        this.a = b;
        this.b = qq6Var;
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
        qq6 qq6Var = this.b;
        switch (b) {
            case 0:
                qq6Var.s.a(qq6Var.n);
                return;
            case 1:
                if (!qq6Var.h) {
                    qq6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = qq6Var.w;
                k5 k5Var = qq6Var.a;
                ArrayList arrayList = qq6Var.c;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                a77 a77Var = (a77) arrayList.get(i2);
                                if (!qq6Var.b(a77Var)) {
                                    String str2 = a77Var.k.attachPath;
                                    TLRPC.Document F0 = a77Var.F0();
                                    TLRPC.Document document = a77Var.f3;
                                    if (document != null) {
                                        str2 = null;
                                        F0 = document;
                                    }
                                    String C = zc4.C(F0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        zc4.H(k5Var.a);
                                        TLRPC.MessageMedia m1 = a77.m1(a77Var);
                                        TLRPC.Document document2 = a77Var.f3;
                                        if (document2 != null) {
                                            file2 = zc4.K(document2, null, false, true);
                                        } else {
                                            File N = zc4.N(a77Var.k, false, true);
                                            if (m1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) m1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = zc4.K(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = N;
                                        }
                                        str2 = file2.toString();
                                    }
                                    File file3 = new File(str2);
                                    if (!file3.exists()) {
                                        qq6Var.r = new CountDownLatch(1);
                                        hl.d3(new vp6(qq6Var, a77Var, (byte) 5));
                                        qq6Var.r.await();
                                    }
                                    if (!qq6Var.f) {
                                        if (!file3.exists()) {
                                            zc4.H(k5Var.a);
                                            file3 = zc4.K(a77Var.k, null, true, true);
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
                                            ed4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            if (z2) {
                                                i = 3;
                                            } else {
                                                i = 2;
                                            }
                                            MediaController.h0(i, file3, C);
                                            qq6Var.n++;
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
                                a77 a77Var2 = (a77) arrayList.get(i3);
                                if (!qq6Var.b(a77Var2)) {
                                    TLRPC.Document F02 = a77Var2.F0();
                                    TLRPC.Document document3 = a77Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = zc4.C(F02);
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
                                    String str3 = a77Var2.k.attachPath;
                                    if (a77Var2.f3 != null) {
                                        str3 = null;
                                    }
                                    if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                        str3 = null;
                                    }
                                    if (a77Var2.f3 != null) {
                                        zc4.H(k5Var.a);
                                        file = zc4.K(a77Var2.f3, null, false, true);
                                    } else {
                                        if (str3 == null || str3.length() == 0) {
                                            zc4.H(k5Var.a);
                                            str3 = zc4.N(a77Var2.k, false, true).toString();
                                        }
                                        file = new File(str3);
                                    }
                                    if (!file.exists()) {
                                        qq6Var.r = new CountDownLatch(1);
                                        hl.d3(new vp6(qq6Var, a77Var2, (byte) 5));
                                        qq6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        qq6Var.a(file, file4, a77Var2.t1());
                                        qq6Var.n++;
                                    }
                                }
                            }
                        }
                        if (qq6Var.d.isEmpty()) {
                            hl.d3(new pq6(qq6Var, (byte) 4));
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        ed4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    qq6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    ed4.g(e3, true);
                    return;
                }
            default:
                id idVar = qq6Var.b;
                k5 k5Var2 = qq6Var.a;
                try {
                    if (idVar.isShowing()) {
                        idVar.dismiss();
                    } else {
                        qq6Var.h = true;
                    }
                    if (qq6Var.s != null) {
                        hl.d3(new pq6(qq6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    ed4.g(e4, true);
                }
                int i5 = k5Var2.a;
                lq7.f(i5).n(qq6Var, 143);
                lq7.f(i5).n(qq6Var, 142);
                lq7.f(i5).n(qq6Var, 144);
                return;
        }
    }
}
