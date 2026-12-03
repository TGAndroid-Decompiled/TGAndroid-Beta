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
public abstract class sq4 {
    public static final jm6 a = new jm6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final kra d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new kra(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((mq4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static rq4 b(String str, Context context, List list, int i) {
        rq4 rq4Var;
        int i2;
        Typeface b2;
        jm6 jm6Var = a;
        c8f.a("getFontSync");
        try {
            Typeface typeface = (Typeface) jm6Var.a(str);
            if (typeface != null) {
                rq4Var = new rq4(typeface);
            } else {
                try {
                    xq4 a2 = lq4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        yq4[] yq4VarArr = (yq4[]) list2.get(0);
                        if (yq4VarArr != null && yq4VarArr.length != 0) {
                            int length = yq4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = yq4VarArr[i3].e;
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
                        rq4Var = new rq4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            o8f o8fVar = rdc.a;
                            c8f.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = rdc.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            yq4[] yq4VarArr2 = (yq4[]) list2.get(0);
                            o8f o8fVar2 = rdc.a;
                            c8f.a("TypefaceCompat.createFromFontInfo");
                            b2 = rdc.a.b(context, yq4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            jm6Var.b(str, b2);
                            rq4Var = new rq4(b2);
                        } else {
                            rq4Var = new rq4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    rq4Var = new rq4(-1);
                }
            }
            return rq4Var;
        } finally {
            Trace.endSection();
        }
    }
}
