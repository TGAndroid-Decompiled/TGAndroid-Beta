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
public abstract class tq4 {
    public static final km6 a = new km6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final lra d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new lra(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((nq4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static sq4 b(String str, Context context, List list, int i) {
        sq4 sq4Var;
        int i2;
        Typeface b2;
        km6 km6Var = a;
        d8f.a("getFontSync");
        try {
            Typeface typeface = (Typeface) km6Var.a(str);
            if (typeface != null) {
                sq4Var = new sq4(typeface);
            } else {
                try {
                    yq4 a2 = mq4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        zq4[] zq4VarArr = (zq4[]) list2.get(0);
                        if (zq4VarArr != null && zq4VarArr.length != 0) {
                            int length = zq4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = zq4VarArr[i3].e;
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
                        sq4Var = new sq4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            p8f p8fVar = sdc.a;
                            d8f.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = sdc.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            zq4[] zq4VarArr2 = (zq4[]) list2.get(0);
                            p8f p8fVar2 = sdc.a;
                            d8f.a("TypefaceCompat.createFromFontInfo");
                            b2 = sdc.a.b(context, zq4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            km6Var.b(str, b2);
                            sq4Var = new sq4(b2);
                        } else {
                            sq4Var = new sq4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    sq4Var = new sq4(-1);
                }
            }
            return sq4Var;
        } finally {
            Trace.endSection();
        }
    }
}
