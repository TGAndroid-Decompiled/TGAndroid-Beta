package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class rs6 implements Runnable {
    public final byte a;
    public final ss6 b;

    public rs6(ss6 ss6Var, byte b) {
        this.a = b;
        this.b = ss6Var;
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
        ss6 ss6Var = this.b;
        switch (b) {
            case 0:
                ss6Var.s.a(ss6Var.n);
                return;
            case 1:
                if (!ss6Var.h) {
                    ss6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = ss6Var.w;
                k5 k5Var = ss6Var.a;
                ArrayList arrayList = ss6Var.c;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                e97 e97Var = (e97) arrayList.get(i2);
                                if (!ss6Var.b(e97Var)) {
                                    String str2 = e97Var.k.attachPath;
                                    TLRPC.Document F0 = e97Var.F0();
                                    TLRPC.Document document = e97Var.f3;
                                    if (document != null) {
                                        str2 = null;
                                        F0 = document;
                                    }
                                    String C = ze4.C(F0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        ze4.H(k5Var.a);
                                        TLRPC.MessageMedia n1 = e97.n1(e97Var);
                                        TLRPC.Document document2 = e97Var.f3;
                                        if (document2 != null) {
                                            file2 = ze4.L(document2, null, false, true);
                                        } else {
                                            File O = ze4.O(e97Var.k, false, true);
                                            if (n1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) n1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = ze4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str2 = file2.toString();
                                    }
                                    File file3 = new File(str2);
                                    if (!file3.exists()) {
                                        ss6Var.r = new CountDownLatch(1);
                                        pl.e3(new kq6(ss6Var, e97Var, (byte) 6));
                                        ss6Var.r.await();
                                    }
                                    if (!ss6Var.f) {
                                        if (!file3.exists()) {
                                            ze4.H(k5Var.a);
                                            file3 = ze4.L(e97Var.k, null, true, true);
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
                                            ef4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            if (z2) {
                                                i = 3;
                                            } else {
                                                i = 2;
                                            }
                                            MediaController.h0(i, file3, C);
                                            ss6Var.n++;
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
                                e97 e97Var2 = (e97) arrayList.get(i3);
                                if (!ss6Var.b(e97Var2)) {
                                    TLRPC.Document F02 = e97Var2.F0();
                                    TLRPC.Document document3 = e97Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = ze4.C(F02);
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
                                    String str3 = e97Var2.k.attachPath;
                                    if (e97Var2.f3 != null) {
                                        str3 = null;
                                    }
                                    if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                        str3 = null;
                                    }
                                    if (e97Var2.f3 != null) {
                                        ze4.H(k5Var.a);
                                        file = ze4.L(e97Var2.f3, null, false, true);
                                    } else {
                                        if (str3 == null || str3.length() == 0) {
                                            ze4.H(k5Var.a);
                                            str3 = ze4.O(e97Var2.k, false, true).toString();
                                        }
                                        file = new File(str3);
                                    }
                                    if (!file.exists()) {
                                        ss6Var.r = new CountDownLatch(1);
                                        pl.e3(new kq6(ss6Var, e97Var2, (byte) 6));
                                        ss6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        ss6Var.a(file, file4, e97Var2.u1());
                                        ss6Var.n++;
                                    }
                                }
                            }
                        }
                        if (ss6Var.d.isEmpty()) {
                            pl.e3(new rs6(ss6Var, (byte) 4));
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        ef4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    ss6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    return;
                }
            default:
                qd qdVar = ss6Var.b;
                k5 k5Var2 = ss6Var.a;
                try {
                    if (qdVar.isShowing()) {
                        qdVar.dismiss();
                    } else {
                        ss6Var.h = true;
                    }
                    if (ss6Var.s != null) {
                        pl.e3(new rs6(ss6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    ef4.g(e4, true);
                }
                int i5 = k5Var2.a;
                rt7.f(i5).n(ss6Var, 145);
                rt7.f(i5).n(ss6Var, 144);
                rt7.f(i5).n(ss6Var, 146);
                return;
        }
    }
}
