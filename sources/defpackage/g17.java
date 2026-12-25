package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class g17 implements Runnable {
    public final byte a;
    public final h17 b;

    public g17(h17 h17Var, byte b) {
        this.a = b;
        this.b = h17Var;
    }

    @Override
    public final void run() {
        byte b;
        boolean z;
        File externalStoragePublicDirectory;
        File file;
        File file2;
        File file3;
        String str;
        File file4;
        int i;
        File file5;
        String absolutePath;
        File file6;
        byte b2 = this.a;
        h17 h17Var = this.b;
        switch (b2) {
            case 0:
                ef efVar = h17Var.b;
                k5 k5Var = h17Var.a;
                try {
                    if (efVar.isShowing()) {
                        efVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        h17Var.h = true;
                    }
                    if (h17Var.s != null) {
                        cn.g3(new g17(h17Var, b));
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                int i2 = k5Var.a;
                v28.f(i2).n(h17Var, 145);
                v28.f(i2).n(h17Var, 144);
                v28.f(i2).n(h17Var, 146);
                return;
            case 1:
                h17Var.s.a(h17Var.n);
                return;
            case 2:
                if (!h17Var.h) {
                    h17Var.b.show();
                    return;
                }
                return;
            case 3:
                AtomicBoolean atomicBoolean = h17Var.x;
                boolean z2 = h17Var.w;
                k5 k5Var2 = h17Var.a;
                ArrayList arrayList = h17Var.c;
                try {
                    byte b3 = 18;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                qh7 qh7Var = (qh7) arrayList.get(i3);
                                if (!h17Var.b(qh7Var)) {
                                    String str2 = qh7Var.k.attachPath;
                                    TLRPC.Document I0 = qh7Var.I0();
                                    TLRPC.Document document = qh7Var.n3;
                                    if (document != null) {
                                        str2 = null;
                                        I0 = document;
                                    }
                                    String D = mk4.D(I0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        mk4.I(k5Var2.a);
                                        TLRPC.MessageMedia q1 = qh7.q1(qh7Var);
                                        TLRPC.Document document2 = qh7Var.n3;
                                        if (document2 != null) {
                                            file6 = mk4.M(document2, null, false, true);
                                        } else {
                                            File P = mk4.P(qh7Var.k, false, true);
                                            if (q1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) q1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file6 = mk4.M(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file6 = P;
                                        }
                                        str2 = file6.toString();
                                    }
                                    File file7 = new File(str2);
                                    if (!file7.exists()) {
                                        h17Var.r = new CountDownLatch(1);
                                        cn.g3(new ht6(h17Var, qh7Var, b3));
                                        h17Var.r.await();
                                    }
                                    if (!h17Var.f) {
                                        if (!file7.exists()) {
                                            mk4.I(k5Var2.a);
                                            file7 = mk4.M(qh7Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str2);
                                            sb.append(" to ");
                                            if (file7 == null) {
                                                absolutePath = null;
                                            } else {
                                                absolutePath = file7.getAbsolutePath();
                                            }
                                            sb.append(absolutePath);
                                            rk4.b(sb.toString());
                                        }
                                        if (file7 != null && file7.exists()) {
                                            if (qh7Var.s4() && qh7Var.n2() != null) {
                                                file4 = n4a.a(qh7Var, file7, atomicBoolean, new jy4(h17Var, h17Var.e, (byte) 1));
                                            } else {
                                                file4 = null;
                                            }
                                            if (!h17Var.f) {
                                                if (z2) {
                                                    i = 3;
                                                } else {
                                                    i = 2;
                                                }
                                                if (file4 != null) {
                                                    file5 = file4;
                                                } else {
                                                    file5 = file7;
                                                }
                                                if (D == null) {
                                                    D = file7.getName();
                                                }
                                                MediaController.c0(i, file5, D);
                                                if (file4 != null) {
                                                    file4.delete();
                                                }
                                                h17Var.n++;
                                            }
                                        }
                                    }
                                }
                                i3++;
                                b3 = 18;
                            }
                        } else {
                            if (z2) {
                                externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC);
                            } else {
                                externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            }
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    qh7 qh7Var2 = (qh7) arrayList.get(i4);
                                    if (!h17Var.b(qh7Var2)) {
                                        TLRPC.Document I02 = qh7Var2.I0();
                                        TLRPC.Document document3 = qh7Var2.n3;
                                        if (document3 != null) {
                                            I02 = document3;
                                        }
                                        String D2 = mk4.D(I02);
                                        File file8 = new File(externalStoragePublicDirectory, D2);
                                        if (file8.exists()) {
                                            int lastIndexOf = D2.lastIndexOf(46);
                                            for (int i5 = 0; i5 < 10; i5++) {
                                                if (lastIndexOf != -1) {
                                                    str = D2.substring(0, lastIndexOf) + "(" + (i5 + 1) + ")" + D2.substring(lastIndexOf);
                                                } else {
                                                    str = D2 + "(" + (i5 + 1) + ")";
                                                }
                                                file8 = new File(externalStoragePublicDirectory, str);
                                                if (file8.exists()) {
                                                }
                                            }
                                        }
                                        if (!file8.exists()) {
                                            file8.createNewFile();
                                        }
                                        String str3 = qh7Var2.k.attachPath;
                                        if (qh7Var2.n3 != null) {
                                            str3 = null;
                                        }
                                        if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                            str3 = null;
                                        }
                                        if (qh7Var2.n3 != null) {
                                            mk4.I(k5Var2.a);
                                            file = null;
                                            file2 = mk4.M(qh7Var2.n3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str3 == null || str3.length() == 0) {
                                                mk4.I(k5Var2.a);
                                                str3 = mk4.P(qh7Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str3);
                                        }
                                        if (!file2.exists()) {
                                            h17Var.r = new CountDownLatch(1);
                                            cn.g3(new ht6(h17Var, qh7Var2, (byte) 18));
                                            h17Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            if (qh7Var2.s4() && qh7Var2.n2() != null) {
                                                file3 = n4a.a(qh7Var2, file2, atomicBoolean, new jy4(h17Var, h17Var.e, (byte) 1));
                                            } else {
                                                file3 = file;
                                            }
                                            if (h17Var.f) {
                                                file8.delete();
                                            } else {
                                                if (file3 != null) {
                                                    file2 = file3;
                                                }
                                                h17Var.a(file2, file8, qh7Var2.x1());
                                                if (file3 != null) {
                                                    file3.delete();
                                                }
                                                h17Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (h17Var.d.isEmpty()) {
                            cn.g3(new g17(h17Var, (byte) 0));
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        rk4.g(e, z);
                        return;
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    h17Var.b.dismiss();
                    return;
                } catch (Exception e4) {
                    rk4.g(e4, true);
                    return;
                }
        }
    }
}
