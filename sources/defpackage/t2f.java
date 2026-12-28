package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class t2f {
    public static final b1i a;
    public static final hp6 b;

    static {
        s0i.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new b1i();
        } else if (i >= 28) {
            a = new w2f();
        } else if (i >= 26) {
            a = new w2f();
        } else {
            if (i >= 24) {
                if (v2f.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new b1i();
                }
            }
            a = new b1i();
        }
        b = new hp6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r12, defpackage.us4 r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, defpackage.ur r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t2f.a(android.content.Context, us4, android.content.res.Resources, int, java.lang.String, int, int, ur):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
