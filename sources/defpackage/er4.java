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
public abstract class er4 {
    public static final an6 a = new an6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final kta d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new kta(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((yq4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static dr4 b(String str, Context context, List list, int i) {
        dr4 dr4Var;
        int i2;
        Typeface b2;
        an6 an6Var = a;
        caf.a("getFontSync");
        try {
            Typeface typeface = (Typeface) an6Var.a(str);
            if (typeface != null) {
                dr4Var = new dr4(typeface);
            } else {
                try {
                    jr4 a2 = xq4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        kr4[] kr4VarArr = (kr4[]) list2.get(0);
                        if (kr4VarArr != null && kr4VarArr.length != 0) {
                            int length = kr4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = kr4VarArr[i3].e;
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
                        dr4Var = new dr4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            paf pafVar = ofc.a;
                            caf.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = ofc.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            kr4[] kr4VarArr2 = (kr4[]) list2.get(0);
                            paf pafVar2 = ofc.a;
                            caf.a("TypefaceCompat.createFromFontInfo");
                            b2 = ofc.a.b(context, kr4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            an6Var.b(str, b2);
                            dr4Var = new dr4(b2);
                        } else {
                            dr4Var = new dr4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    dr4Var = new dr4(-1);
                }
            }
            return dr4Var;
        } finally {
            Trace.endSection();
        }
    }
}
