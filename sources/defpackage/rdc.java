package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class rdc {
    public static final o8f a;
    public static final jm6 b;

    static {
        c8f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new o8f();
        } else if (i >= 28) {
            a = new udc();
        } else if (i >= 26) {
            a = new udc();
        } else {
            if (i >= 24) {
                if (tdc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new o8f();
                }
            }
            a = new o8f();
        }
        b = new jm6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r12, defpackage.tq4 r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, defpackage.uq r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rdc.a(android.content.Context, tq4, android.content.res.Resources, int, java.lang.String, int, int, uq):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
