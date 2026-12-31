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
public abstract class gq4 {
    public static final lm6 a = new lm6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final zoa d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new zoa(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((aq4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static fq4 b(String str, Context context, List list, int i) {
        fq4 fq4Var;
        int i2;
        Typeface b2;
        lm6 lm6Var = a;
        pdi.a("getFontSync");
        try {
            Typeface typeface = (Typeface) lm6Var.a(str);
            if (typeface != null) {
                fq4Var = new fq4(typeface);
            } else {
                try {
                    lq4 a2 = zp4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        mq4[] mq4VarArr = (mq4[]) list2.get(0);
                        if (mq4VarArr != null && mq4VarArr.length != 0) {
                            int length = mq4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = mq4VarArr[i3].e;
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
                        fq4Var = new fq4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            wdi wdiVar = qef.a;
                            pdi.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = qef.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            mq4[] mq4VarArr2 = (mq4[]) list2.get(0);
                            wdi wdiVar2 = qef.a;
                            pdi.a("TypefaceCompat.createFromFontInfo");
                            b2 = qef.a.b(context, mq4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            lm6Var.b(str, b2);
                            fq4Var = new fq4(b2);
                        } else {
                            fq4Var = new fq4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    fq4Var = new fq4(-1);
                }
            }
            return fq4Var;
        } finally {
            Trace.endSection();
        }
    }
}
