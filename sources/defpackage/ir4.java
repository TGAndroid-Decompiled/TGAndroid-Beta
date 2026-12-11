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
public abstract class ir4 {
    public static final fo6 a = new fo6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final aua d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new aua(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((cr4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static hr4 b(String str, Context context, List list, int i) {
        hr4 hr4Var;
        int i2;
        Typeface b2;
        fo6 fo6Var = a;
        qaf.a("getFontSync");
        try {
            Typeface typeface = (Typeface) fo6Var.a(str);
            if (typeface != null) {
                hr4Var = new hr4(typeface);
            } else {
                try {
                    nr4 a2 = br4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        or4[] or4VarArr = (or4[]) list2.get(0);
                        if (or4VarArr != null && or4VarArr.length != 0) {
                            int length = or4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = or4VarArr[i3].e;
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
                        hr4Var = new hr4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            bbf bbfVar = wfc.a;
                            qaf.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = wfc.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            or4[] or4VarArr2 = (or4[]) list2.get(0);
                            bbf bbfVar2 = wfc.a;
                            qaf.a("TypefaceCompat.createFromFontInfo");
                            b2 = wfc.a.b(context, or4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            fo6Var.b(str, b2);
                            hr4Var = new hr4(b2);
                        } else {
                            hr4Var = new hr4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    hr4Var = new hr4(-1);
                }
            }
            return hr4Var;
        } finally {
            Trace.endSection();
        }
    }
}
