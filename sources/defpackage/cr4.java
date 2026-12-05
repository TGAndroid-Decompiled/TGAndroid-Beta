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
public abstract class cr4 {
    public static final vm6 a = new vm6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final xsa d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new xsa(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((wq4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static br4 b(String str, Context context, List list, int i) {
        br4 br4Var;
        int i2;
        Typeface b2;
        vm6 vm6Var = a;
        x9f.a("getFontSync");
        try {
            Typeface typeface = (Typeface) vm6Var.a(str);
            if (typeface != null) {
                br4Var = new br4(typeface);
            } else {
                try {
                    hr4 a2 = vq4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        ir4[] ir4VarArr = (ir4[]) list2.get(0);
                        if (ir4VarArr != null && ir4VarArr.length != 0) {
                            int length = ir4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = ir4VarArr[i3].e;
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
                        br4Var = new br4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            jaf jafVar = hfc.a;
                            x9f.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = hfc.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            ir4[] ir4VarArr2 = (ir4[]) list2.get(0);
                            jaf jafVar2 = hfc.a;
                            x9f.a("TypefaceCompat.createFromFontInfo");
                            b2 = hfc.a.b(context, ir4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            vm6Var.b(str, b2);
                            br4Var = new br4(b2);
                        } else {
                            br4Var = new br4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    br4Var = new br4(-1);
                }
            }
            return br4Var;
        } finally {
            Trace.endSection();
        }
    }
}
