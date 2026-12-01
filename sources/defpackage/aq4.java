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
public abstract class aq4 {
    public static final ql6 a = new ql6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final uqa d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new uqa(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((up4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static zp4 b(String str, Context context, List list, int i) {
        zp4 zp4Var;
        int i2;
        Typeface b2;
        ql6 ql6Var = a;
        d7f.a("getFontSync");
        try {
            Typeface typeface = (Typeface) ql6Var.a(str);
            if (typeface != null) {
                zp4Var = new zp4(typeface);
            } else {
                try {
                    fq4 a2 = tp4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                        }
                        i2 = -3;
                    } else {
                        gq4[] gq4VarArr = (gq4[]) list2.get(0);
                        if (gq4VarArr != null && gq4VarArr.length != 0) {
                            int length = gq4VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    int i4 = gq4VarArr[i3].e;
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
                        zp4Var = new zp4(i2);
                    } else {
                        if (list2.size() > 1 && Build.VERSION.SDK_INT >= 29) {
                            o7f o7fVar = vcc.a;
                            d7f.a("TypefaceCompat.createFromFontInfoWithFallback");
                            b2 = vcc.a.c(context, list2, i);
                            Trace.endSection();
                        } else {
                            gq4[] gq4VarArr2 = (gq4[]) list2.get(0);
                            o7f o7fVar2 = vcc.a;
                            d7f.a("TypefaceCompat.createFromFontInfo");
                            b2 = vcc.a.b(context, gq4VarArr2, i);
                            Trace.endSection();
                        }
                        if (b2 != null) {
                            ql6Var.b(str, b2);
                            zp4Var = new zp4(b2);
                        } else {
                            zp4Var = new zp4(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    zp4Var = new zp4(-1);
                }
            }
            return zp4Var;
        } finally {
            Trace.endSection();
        }
    }
}
