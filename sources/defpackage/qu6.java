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
public final class qu6 implements Runnable {
    public final byte a;
    public final ru6 b;

    public qu6(ru6 ru6Var, byte b) {
        this.a = b;
        this.b = ru6Var;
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
        ru6 ru6Var = this.b;
        switch (b2) {
            case 0:
                ze zeVar = ru6Var.b;
                j5 j5Var = ru6Var.a;
                try {
                    if (zeVar.isShowing()) {
                        zeVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        ru6Var.h = true;
                    }
                    if (ru6Var.s != null) {
                        nm.h3(new qu6(ru6Var, b));
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                int i2 = j5Var.a;
                yv7.f(i2).n(ru6Var, 145);
                yv7.f(i2).n(ru6Var, 144);
                yv7.f(i2).n(ru6Var, 146);
                return;
            case 1:
                ru6Var.s.a(ru6Var.n);
                return;
            case 2:
                if (!ru6Var.h) {
                    ru6Var.b.show();
                    return;
                }
                return;
            case 3:
                AtomicBoolean atomicBoolean = ru6Var.x;
                boolean z2 = ru6Var.w;
                j5 j5Var2 = ru6Var.a;
                ArrayList arrayList = ru6Var.c;
                try {
                    byte b3 = 18;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                xa7 xa7Var = (xa7) arrayList.get(i3);
                                if (!ru6Var.b(xa7Var)) {
                                    String str2 = xa7Var.k.attachPath;
                                    TLRPC.Document I0 = xa7Var.I0();
                                    TLRPC.Document document = xa7Var.n3;
                                    if (document != null) {
                                        str2 = null;
                                        I0 = document;
                                    }
                                    String D = og4.D(I0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        og4.I(j5Var2.a);
                                        TLRPC.MessageMedia r1 = xa7.r1(xa7Var);
                                        TLRPC.Document document2 = xa7Var.n3;
                                        if (document2 != null) {
                                            file6 = og4.M(document2, null, false, true);
                                        } else {
                                            File P = og4.P(xa7Var.k, false, true);
                                            if (r1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) r1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file6 = og4.M(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file6 = P;
                                        }
                                        str2 = file6.toString();
                                    }
                                    File file7 = new File(str2);
                                    if (!file7.exists()) {
                                        ru6Var.r = new CountDownLatch(1);
                                        nm.h3(new vm6(ru6Var, xa7Var, b3));
                                        ru6Var.r.await();
                                    }
                                    if (!ru6Var.f) {
                                        if (!file7.exists()) {
                                            og4.I(j5Var2.a);
                                            file7 = og4.M(xa7Var.k, null, true, true);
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
                                            tg4.b(sb.toString());
                                        }
                                        if (file7 != null && file7.exists()) {
                                            if (xa7Var.t4() && xa7Var.o2() != null) {
                                                file4 = yv9.a(xa7Var, file7, atomicBoolean, new gu4(ru6Var, ru6Var.e, (byte) 1));
                                            } else {
                                                file4 = null;
                                            }
                                            if (!ru6Var.f) {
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
                                                ru6Var.n++;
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
                                    xa7 xa7Var2 = (xa7) arrayList.get(i4);
                                    if (!ru6Var.b(xa7Var2)) {
                                        TLRPC.Document I02 = xa7Var2.I0();
                                        TLRPC.Document document3 = xa7Var2.n3;
                                        if (document3 != null) {
                                            I02 = document3;
                                        }
                                        String D2 = og4.D(I02);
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
                                        String str3 = xa7Var2.k.attachPath;
                                        if (xa7Var2.n3 != null) {
                                            str3 = null;
                                        }
                                        if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                            str3 = null;
                                        }
                                        if (xa7Var2.n3 != null) {
                                            og4.I(j5Var2.a);
                                            file = null;
                                            file2 = og4.M(xa7Var2.n3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str3 == null || str3.length() == 0) {
                                                og4.I(j5Var2.a);
                                                str3 = og4.P(xa7Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str3);
                                        }
                                        if (!file2.exists()) {
                                            ru6Var.r = new CountDownLatch(1);
                                            nm.h3(new vm6(ru6Var, xa7Var2, (byte) 18));
                                            ru6Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            if (xa7Var2.t4() && xa7Var2.o2() != null) {
                                                file3 = yv9.a(xa7Var2, file2, atomicBoolean, new gu4(ru6Var, ru6Var.e, (byte) 1));
                                            } else {
                                                file3 = file;
                                            }
                                            if (ru6Var.f) {
                                                file8.delete();
                                            } else {
                                                if (file3 != null) {
                                                    file2 = file3;
                                                }
                                                ru6Var.a(file2, file8, xa7Var2.y1());
                                                if (file3 != null) {
                                                    file3.delete();
                                                }
                                                ru6Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (ru6Var.d.isEmpty()) {
                            nm.h3(new qu6(ru6Var, (byte) 0));
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        tg4.g(e, z);
                        return;
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    ru6Var.b.dismiss();
                    return;
                } catch (Exception e4) {
                    tg4.g(e4, true);
                    return;
                }
        }
    }
}
