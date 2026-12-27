package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class bce {
    public static final eah a;
    public static final pv6 b;

    static {
        v9h.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new eah();
        } else if (i >= 28) {
            a = new ece();
        } else if (i >= 26) {
            a = new ece();
        } else {
            if (i >= 24) {
                if (dce.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new eah();
                }
            }
            a = new eah();
        }
        b = new pv6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r12, defpackage.tw4 r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, defpackage.hs r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bce.a(android.content.Context, tw4, android.content.res.Resources, int, java.lang.String, int, int, hs):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
