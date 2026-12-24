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
public final class v17 implements Runnable {
    public final byte a;
    public final w17 b;

    public v17(w17 w17Var, byte b) {
        this.a = b;
        this.b = w17Var;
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
        w17 w17Var = this.b;
        switch (b2) {
            case 0:
                ef efVar = w17Var.b;
                k5 k5Var = w17Var.a;
                try {
                    if (efVar.isShowing()) {
                        efVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        w17Var.h = true;
                    }
                    if (w17Var.s != null) {
                        cn.g3(new v17(w17Var, b));
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                int i2 = k5Var.a;
                j38.f(i2).n(w17Var, 145);
                j38.f(i2).n(w17Var, 144);
                j38.f(i2).n(w17Var, 146);
                return;
            case 1:
                w17Var.s.a(w17Var.n);
                return;
            case 2:
                if (!w17Var.h) {
                    w17Var.b.show();
                    return;
                }
                return;
            case 3:
                AtomicBoolean atomicBoolean = w17Var.x;
                boolean z2 = w17Var.w;
                k5 k5Var2 = w17Var.a;
                ArrayList arrayList = w17Var.c;
                try {
                    byte b3 = 19;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                fi7 fi7Var = (fi7) arrayList.get(i3);
                                if (!w17Var.b(fi7Var)) {
                                    String str2 = fi7Var.k.attachPath;
                                    TLRPC.Document I0 = fi7Var.I0();
                                    TLRPC.Document document = fi7Var.n3;
                                    if (document != null) {
                                        str2 = null;
                                        I0 = document;
                                    }
                                    String D = ok4.D(I0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        ok4.I(k5Var2.a);
                                        TLRPC.MessageMedia q1 = fi7.q1(fi7Var);
                                        TLRPC.Document document2 = fi7Var.n3;
                                        if (document2 != null) {
                                            file6 = ok4.M(document2, null, false, true);
                                        } else {
                                            File P = ok4.P(fi7Var.k, false, true);
                                            if (q1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) q1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file6 = ok4.M(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file6 = P;
                                        }
                                        str2 = file6.toString();
                                    }
                                    File file7 = new File(str2);
                                    if (!file7.exists()) {
                                        w17Var.r = new CountDownLatch(1);
                                        cn.g3(new kt6(w17Var, fi7Var, b3));
                                        w17Var.r.await();
                                    }
                                    if (!w17Var.f) {
                                        if (!file7.exists()) {
                                            ok4.I(k5Var2.a);
                                            file7 = ok4.M(fi7Var.k, null, true, true);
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
                                            tk4.b(sb.toString());
                                        }
                                        if (file7 != null && file7.exists()) {
                                            if (fi7Var.s4() && fi7Var.n2() != null) {
                                                file4 = o5a.a(fi7Var, file7, atomicBoolean, new ly4(w17Var, w17Var.e, (byte) 1));
                                            } else {
                                                file4 = null;
                                            }
                                            if (!w17Var.f) {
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
                                                w17Var.n++;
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
                                    fi7 fi7Var2 = (fi7) arrayList.get(i4);
                                    if (!w17Var.b(fi7Var2)) {
                                        TLRPC.Document I02 = fi7Var2.I0();
                                        TLRPC.Document document3 = fi7Var2.n3;
                                        if (document3 != null) {
                                            I02 = document3;
                                        }
                                        String D2 = ok4.D(I02);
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
                                        String str3 = fi7Var2.k.attachPath;
                                        if (fi7Var2.n3 != null) {
                                            str3 = null;
                                        }
                                        if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                            str3 = null;
                                        }
                                        if (fi7Var2.n3 != null) {
                                            ok4.I(k5Var2.a);
                                            file = null;
                                            file2 = ok4.M(fi7Var2.n3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str3 == null || str3.length() == 0) {
                                                ok4.I(k5Var2.a);
                                                str3 = ok4.P(fi7Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str3);
                                        }
                                        if (!file2.exists()) {
                                            w17Var.r = new CountDownLatch(1);
                                            cn.g3(new kt6(w17Var, fi7Var2, (byte) 19));
                                            w17Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            if (fi7Var2.s4() && fi7Var2.n2() != null) {
                                                file3 = o5a.a(fi7Var2, file2, atomicBoolean, new ly4(w17Var, w17Var.e, (byte) 1));
                                            } else {
                                                file3 = file;
                                            }
                                            if (w17Var.f) {
                                                file8.delete();
                                            } else {
                                                if (file3 != null) {
                                                    file2 = file3;
                                                }
                                                w17Var.a(file2, file8, fi7Var2.x1());
                                                if (file3 != null) {
                                                    file3.delete();
                                                }
                                                w17Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (w17Var.d.isEmpty()) {
                            cn.g3(new v17(w17Var, (byte) 0));
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        tk4.g(e, z);
                        return;
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    w17Var.b.dismiss();
                    return;
                } catch (Exception e4) {
                    tk4.g(e4, true);
                    return;
                }
        }
    }
}
