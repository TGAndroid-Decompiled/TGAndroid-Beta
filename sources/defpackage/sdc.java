package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class sdc {
    public static final p8f a;
    public static final km6 b;

    static {
        d8f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new p8f();
        } else if (i >= 28) {
            a = new vdc();
        } else if (i >= 26) {
            a = new vdc();
        } else {
            if (i >= 24) {
                if (udc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new p8f();
                }
            }
            a = new p8f();
        }
        b = new km6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r12, defpackage.uq4 r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, defpackage.uq r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sdc.a(android.content.Context, uq4, android.content.res.Resources, int, java.lang.String, int, int, uq):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
