package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class okc {
    public static final pgf a;
    public static final up6 b;

    static {
        dgf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new pgf();
        } else if (i >= 28) {
            a = new rkc();
        } else if (i >= 26) {
            a = new rkc();
        } else {
            if (i >= 24) {
                if (qkc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new pgf();
                }
            }
            a = new pgf();
        }
        b = new up6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r14, defpackage.zr4 r15, android.content.res.Resources r16, int r17, java.lang.String r18, int r19, int r20, defpackage.ir r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.okc.a(android.content.Context, zr4, android.content.res.Resources, int, java.lang.String, int, int, ir):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
