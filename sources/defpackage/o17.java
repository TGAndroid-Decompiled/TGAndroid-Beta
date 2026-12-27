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
public final class o17 implements Runnable {
    public final byte a;
    public final p17 b;

    public o17(p17 p17Var, byte b) {
        this.a = b;
        this.b = p17Var;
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
        p17 p17Var = this.b;
        switch (b2) {
            case 0:
                df dfVar = p17Var.b;
                k5 k5Var = p17Var.a;
                try {
                    if (dfVar.isShowing()) {
                        dfVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        p17Var.h = true;
                    }
                    if (p17Var.s != null) {
                        an.h3(new o17(p17Var, b));
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                int i2 = k5Var.a;
                e38.f(i2).n(p17Var, 145);
                e38.f(i2).n(p17Var, 144);
                e38.f(i2).n(p17Var, 146);
                return;
            case 1:
                p17Var.s.a(p17Var.n);
                return;
            case 2:
                if (!p17Var.h) {
                    p17Var.b.show();
                    return;
                }
                return;
            case 3:
                AtomicBoolean atomicBoolean = p17Var.x;
                boolean z2 = p17Var.w;
                k5 k5Var2 = p17Var.a;
                ArrayList arrayList = p17Var.c;
                try {
                    byte b3 = 19;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                vh7 vh7Var = (vh7) arrayList.get(i3);
                                if (!p17Var.b(vh7Var)) {
                                    String str2 = vh7Var.k.attachPath;
                                    TLRPC.Document I0 = vh7Var.I0();
                                    TLRPC.Document document = vh7Var.n3;
                                    if (document != null) {
                                        str2 = null;
                                        I0 = document;
                                    }
                                    String D = hk4.D(I0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        hk4.I(k5Var2.a);
                                        TLRPC.MessageMedia q1 = vh7.q1(vh7Var);
                                        TLRPC.Document document2 = vh7Var.n3;
                                        if (document2 != null) {
                                            file6 = hk4.M(document2, null, false, true);
                                        } else {
                                            File P = hk4.P(vh7Var.k, false, true);
                                            if (q1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) q1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file6 = hk4.M(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file6 = P;
                                        }
                                        str2 = file6.toString();
                                    }
                                    File file7 = new File(str2);
                                    if (!file7.exists()) {
                                        p17Var.r = new CountDownLatch(1);
                                        an.h3(new dt6(p17Var, vh7Var, b3));
                                        p17Var.r.await();
                                    }
                                    if (!p17Var.f) {
                                        if (!file7.exists()) {
                                            hk4.I(k5Var2.a);
                                            file7 = hk4.M(vh7Var.k, null, true, true);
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
                                            mk4.b(sb.toString());
                                        }
                                        if (file7 != null && file7.exists()) {
                                            if (vh7Var.s4() && vh7Var.n2() != null) {
                                                file4 = g5a.a(vh7Var, file7, atomicBoolean, new fy4(p17Var, p17Var.e, (byte) 1));
                                            } else {
                                                file4 = null;
                                            }
                                            if (!p17Var.f) {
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
                                                p17Var.n++;
                                            }
                                        }
                                    }
                                }
                                i3++;
                                b3 = 19;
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
                                    vh7 vh7Var2 = (vh7) arrayList.get(i4);
                                    if (!p17Var.b(vh7Var2)) {
                                        TLRPC.Document I02 = vh7Var2.I0();
                                        TLRPC.Document document3 = vh7Var2.n3;
                                        if (document3 != null) {
                                            I02 = document3;
                                        }
                                        String D2 = hk4.D(I02);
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
                                        String str3 = vh7Var2.k.attachPath;
                                        if (vh7Var2.n3 != null) {
                                            str3 = null;
                                        }
                                        if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                            str3 = null;
                                        }
                                        if (vh7Var2.n3 != null) {
                                            hk4.I(k5Var2.a);
                                            file = null;
                                            file2 = hk4.M(vh7Var2.n3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str3 == null || str3.length() == 0) {
                                                hk4.I(k5Var2.a);
                                                str3 = hk4.P(vh7Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str3);
                                        }
                                        if (!file2.exists()) {
                                            p17Var.r = new CountDownLatch(1);
                                            an.h3(new dt6(p17Var, vh7Var2, (byte) 19));
                                            p17Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            if (vh7Var2.s4() && vh7Var2.n2() != null) {
                                                file3 = g5a.a(vh7Var2, file2, atomicBoolean, new fy4(p17Var, p17Var.e, (byte) 1));
                                            } else {
                                                file3 = file;
                                            }
                                            if (p17Var.f) {
                                                file8.delete();
                                            } else {
                                                if (file3 != null) {
                                                    file2 = file3;
                                                }
                                                p17Var.a(file2, file8, vh7Var2.x1());
                                                if (file3 != null) {
                                                    file3.delete();
                                                }
                                                p17Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (p17Var.d.isEmpty()) {
                            an.h3(new o17(p17Var, (byte) 0));
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        mk4.g(e, z);
                        return;
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    p17Var.b.dismiss();
                    return;
                } catch (Exception e4) {
                    mk4.g(e4, true);
                    return;
                }
        }
    }
}
