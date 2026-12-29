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
public abstract class us4 {
    public static final cq6 a = new cq6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final qva d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new qva(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((os4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static ts4 b(String str, Context context, List list, int i) {
        ts4 ts4Var;
        int i2;
        Typeface b2;
        cq6 cq6Var = a;
        j4i.a("getFontSync");
        try {
            Typeface typeface = (Typeface) cq6Var.a(str);
            if (typeface != null) {
                ts4Var = new ts4(typeface);
            } else {
                try {
                    zs4 a2 = ns4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        at4[] at4VarArr = (at4[]) list2.get(0);
                        if (at4VarArr != null && at4VarArr.length != 0) {
                            int length = at4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = at4VarArr[i3].e;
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
                        ts4Var = new ts4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            t4i t4iVar = l6f.a;
                            j4i.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = l6f.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            at4[] at4VarArr2 = (at4[]) list2.get(0);
                            t4i t4iVar2 = l6f.a;
                            j4i.a("TypefaceCompat.createFromFontInfo");
                            b2 = l6f.a.b(context, at4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            cq6Var.b(str, b2);
                            ts4Var = new ts4(b2);
                        } else {
                            ts4Var = new ts4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    ts4Var = new ts4(-1);
                }
            }
            return ts4Var;
        } finally {
            Trace.endSection();
        }
    }
}
