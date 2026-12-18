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
public final class k07 implements Runnable {
    public final byte a;
    public final l07 b;

    public k07(l07 l07Var, byte b) {
        this.a = b;
        this.b = l07Var;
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
        l07 l07Var = this.b;
        switch (b2) {
            case 0:
                ee eeVar = l07Var.b;
                k5 k5Var = l07Var.a;
                try {
                    if (eeVar.isShowing()) {
                        eeVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        l07Var.h = true;
                    }
                    if (l07Var.s != null) {
                        cm.f3(new k07(l07Var, b));
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                int i2 = k5Var.a;
                v18.f(i2).n(l07Var, 145);
                v18.f(i2).n(l07Var, 144);
                v18.f(i2).n(l07Var, 146);
                return;
            case 1:
                l07Var.s.a(l07Var.n);
                return;
            case 2:
                if (!l07Var.h) {
                    l07Var.b.show();
                    return;
                }
                return;
            case 3:
                AtomicBoolean atomicBoolean = l07Var.x;
                boolean z2 = l07Var.w;
                k5 k5Var2 = l07Var.a;
                ArrayList arrayList = l07Var.c;
                try {
                    byte b3 = 17;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                ug7 ug7Var = (ug7) arrayList.get(i3);
                                if (!l07Var.b(ug7Var)) {
                                    String str2 = ug7Var.k.attachPath;
                                    TLRPC.Document F0 = ug7Var.F0();
                                    TLRPC.Document document = ug7Var.j3;
                                    if (document != null) {
                                        str2 = null;
                                        F0 = document;
                                    }
                                    String C = kj4.C(F0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        kj4.H(k5Var2.a);
                                        TLRPC.MessageMedia n1 = ug7.n1(ug7Var);
                                        TLRPC.Document document2 = ug7Var.j3;
                                        if (document2 != null) {
                                            file6 = kj4.L(document2, null, false, true);
                                        } else {
                                            File O = kj4.O(ug7Var.k, false, true);
                                            if (n1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) n1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file6 = kj4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file6 = O;
                                        }
                                        str2 = file6.toString();
                                    }
                                    File file7 = new File(str2);
                                    if (!file7.exists()) {
                                        l07Var.r = new CountDownLatch(1);
                                        cm.f3(new ps6(l07Var, ug7Var, b3));
                                        l07Var.r.await();
                                    }
                                    if (!l07Var.f) {
                                        if (!file7.exists()) {
                                            kj4.H(k5Var2.a);
                                            file7 = kj4.L(ug7Var.k, null, true, true);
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
                                            pj4.b(sb.toString());
                                        }
                                        if (file7 != null && file7.exists()) {
                                            if (ug7Var.l4() && ug7Var.j2() != null) {
                                                file4 = z3a.a(ug7Var, file7, atomicBoolean, new hx4(l07Var, l07Var.e, (byte) 1));
                                            } else {
                                                file4 = null;
                                            }
                                            if (!l07Var.f) {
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
                                                if (C == null) {
                                                    C = file7.getName();
                                                }
                                                MediaController.c0(i, file5, C);
                                                if (file4 != null) {
                                                    file4.delete();
                                                }
                                                l07Var.n++;
                                            }
                                        }
                                    }
                                }
                                i3++;
                                b3 = 17;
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
                                    ug7 ug7Var2 = (ug7) arrayList.get(i4);
                                    if (!l07Var.b(ug7Var2)) {
                                        TLRPC.Document F02 = ug7Var2.F0();
                                        TLRPC.Document document3 = ug7Var2.j3;
                                        if (document3 != null) {
                                            F02 = document3;
                                        }
                                        String C2 = kj4.C(F02);
                                        File file8 = new File(externalStoragePublicDirectory, C2);
                                        if (file8.exists()) {
                                            int lastIndexOf = C2.lastIndexOf(46);
                                            for (int i5 = 0; i5 < 10; i5++) {
                                                if (lastIndexOf != -1) {
                                                    str = C2.substring(0, lastIndexOf) + "(" + (i5 + 1) + ")" + C2.substring(lastIndexOf);
                                                } else {
                                                    str = C2 + "(" + (i5 + 1) + ")";
                                                }
                                                file8 = new File(externalStoragePublicDirectory, str);
                                                if (file8.exists()) {
                                                }
                                            }
                                        }
                                        if (!file8.exists()) {
                                            file8.createNewFile();
                                        }
                                        String str3 = ug7Var2.k.attachPath;
                                        if (ug7Var2.j3 != null) {
                                            str3 = null;
                                        }
                                        if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                            str3 = null;
                                        }
                                        if (ug7Var2.j3 != null) {
                                            kj4.H(k5Var2.a);
                                            file = null;
                                            file2 = kj4.L(ug7Var2.j3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str3 == null || str3.length() == 0) {
                                                kj4.H(k5Var2.a);
                                                str3 = kj4.O(ug7Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str3);
                                        }
                                        if (!file2.exists()) {
                                            l07Var.r = new CountDownLatch(1);
                                            cm.f3(new ps6(l07Var, ug7Var2, (byte) 17));
                                            l07Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            if (ug7Var2.l4() && ug7Var2.j2() != null) {
                                                file3 = z3a.a(ug7Var2, file2, atomicBoolean, new hx4(l07Var, l07Var.e, (byte) 1));
                                            } else {
                                                file3 = file;
                                            }
                                            if (l07Var.f) {
                                                file8.delete();
                                            } else {
                                                if (file3 != null) {
                                                    file2 = file3;
                                                }
                                                l07Var.a(file2, file8, ug7Var2.u1());
                                                if (file3 != null) {
                                                    file3.delete();
                                                }
                                                l07Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (l07Var.d.isEmpty()) {
                            cm.f3(new k07(l07Var, (byte) 0));
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        pj4.g(e, z);
                        return;
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    l07Var.b.dismiss();
                    return;
                } catch (Exception e4) {
                    pj4.g(e4, true);
                    return;
                }
        }
    }
}
