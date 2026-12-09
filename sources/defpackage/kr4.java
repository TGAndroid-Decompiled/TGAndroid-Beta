package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public abstract class kr4 {
    public static final go6 a = new go6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final hua d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new hua(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((er4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static jr4 b(String str, Context context, List list, int i) {
        jr4 jr4Var;
        int i2;
        Typeface b2;
        go6 go6Var = a;
        zaf.a("getFontSync");
        try {
            Typeface typeface = (Typeface) go6Var.a(str);
            if (typeface != null) {
                jr4Var = new jr4(typeface);
            } else {
                try {
                    pr4 a2 = dr4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        qr4[] qr4VarArr = (qr4[]) list2.get(0);
                        if (qr4VarArr != null && qr4VarArr.length != 0) {
                            int length = qr4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = qr4VarArr[i3].e;
                                    if (i4 != 0) {
                                        if (i4 >= 0) {
                                            i2 = i4;
                                        }
                                    } else {
                                        i3++;
                                    }
                                } else {
                                    i2 = 0;
                                    break;
                                }
                            }
                            i2 = -3;
                        } else {
                            i2 = 1;
                        }
                    }
                    if (i2 != 0) {
                        jr4Var = new jr4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            jbf jbfVar = igc.a;
                            zaf.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = igc.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            qr4[] qr4VarArr2 = (qr4[]) list2.get(0);
                            jbf jbfVar2 = igc.a;
                            zaf.a("TypefaceCompat.createFromFontInfo");
                            b2 = igc.a.b(context, qr4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            go6Var.b(str, b2);
                            jr4Var = new jr4(b2);
                        } else {
                            jr4Var = new jr4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    jr4Var = new jr4(-1);
                }
            }
            return jr4Var;
        } finally {
            Trace.endSection();
        }
    }
}
