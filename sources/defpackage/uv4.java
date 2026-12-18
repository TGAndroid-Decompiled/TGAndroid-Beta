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
public abstract class uv4 {
    public static final mu6 a = new mu6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final j3b d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new j3b(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((ov4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static tv4 b(String str, Context context, List list, int i) {
        tv4 tv4Var;
        int i2;
        Typeface b2;
        mu6 mu6Var = a;
        vnf.a("getFontSync");
        try {
            Typeface typeface = (Typeface) mu6Var.a(str);
            if (typeface != null) {
                tv4Var = new tv4(typeface);
            } else {
                try {
                    zv4 a2 = nv4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        aw4[] aw4VarArr = (aw4[]) list2.get(0);
                        if (aw4VarArr != null && aw4VarArr.length != 0) {
                            int length = aw4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = aw4VarArr[i3].e;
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
                        tv4Var = new tv4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            eof eofVar = pqc.a;
                            vnf.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = pqc.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            aw4[] aw4VarArr2 = (aw4[]) list2.get(0);
                            eof eofVar2 = pqc.a;
                            vnf.a("TypefaceCompat.createFromFontInfo");
                            b2 = pqc.a.b(context, aw4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            mu6Var.b(str, b2);
                            tv4Var = new tv4(b2);
                        } else {
                            tv4Var = new tv4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    tv4Var = new tv4(-1);
                }
            }
            return tv4Var;
        } finally {
            Trace.endSection();
        }
    }
}
