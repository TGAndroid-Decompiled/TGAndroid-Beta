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
public abstract class dp4 {
    public static final sk6 a = new sk6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final npa d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new npa(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((xo4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static cp4 b(String str, Context context, List list, int i) {
        cp4 cp4Var;
        int i2;
        Typeface b2;
        sk6 sk6Var = a;
        h5f.a("getFontSync");
        try {
            Typeface typeface = (Typeface) sk6Var.a(str);
            if (typeface != null) {
                cp4Var = new cp4(typeface);
            } else {
                try {
                    ip4 a2 = wo4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        jp4[] jp4VarArr = (jp4[]) list2.get(0);
                        if (jp4VarArr != null && jp4VarArr.length != 0) {
                            int length = jp4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = jp4VarArr[i3].e;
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
                        cp4Var = new cp4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            j6f j6fVar = qbc.a;
                            h5f.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = qbc.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            jp4[] jp4VarArr2 = (jp4[]) list2.get(0);
                            j6f j6fVar2 = qbc.a;
                            h5f.a("TypefaceCompat.createFromFontInfo");
                            b2 = qbc.a.b(context, jp4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            sk6Var.b(str, b2);
                            cp4Var = new cp4(b2);
                        } else {
                            cp4Var = new cp4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    cp4Var = new cp4(-1);
                }
            }
            return cp4Var;
        } finally {
            Trace.endSection();
        }
    }
}
