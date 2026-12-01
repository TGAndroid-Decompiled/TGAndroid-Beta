package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class vcc {
    public static final o7f a;
    public static final ql6 b;

    static {
        d7f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new o7f();
        } else if (i >= 28) {
            a = new ycc();
        } else if (i >= 26) {
            a = new ycc();
        } else {
            if (i >= 24) {
                if (xcc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new o7f();
                }
            }
            a = new o7f();
        }
        b = new ql6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r12, defpackage.bq4 r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, defpackage.hq r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vcc.a(android.content.Context, bq4, android.content.res.Resources, int, java.lang.String, int, int, hq):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
