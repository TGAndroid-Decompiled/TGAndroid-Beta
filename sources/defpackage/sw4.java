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
public abstract class sw4 {
    public static final pv6 a = new pv6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final x4b d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new x4b(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((mw4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static rw4 b(String str, Context context, List list, int i) {
        rw4 rw4Var;
        int i2;
        Typeface b2;
        pv6 pv6Var = a;
        v9h.a("getFontSync");
        try {
            Typeface typeface = (Typeface) pv6Var.a(str);
            if (typeface != null) {
                rw4Var = new rw4(typeface);
            } else {
                try {
                    xw4 a2 = lw4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        yw4[] yw4VarArr = (yw4[]) list2.get(0);
                        if (yw4VarArr != null && yw4VarArr.length != 0) {
                            int length = yw4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = yw4VarArr[i3].e;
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
                        rw4Var = new rw4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            eah eahVar = bce.a;
                            v9h.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = bce.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            yw4[] yw4VarArr2 = (yw4[]) list2.get(0);
                            eah eahVar2 = bce.a;
                            v9h.a("TypefaceCompat.createFromFontInfo");
                            b2 = bce.a.b(context, yw4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            pv6Var.b(str, b2);
                            rw4Var = new rw4(b2);
                        } else {
                            rw4Var = new rw4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    rw4Var = new rw4(-1);
                }
            }
            return rw4Var;
        } finally {
            Trace.endSection();
        }
    }
}
