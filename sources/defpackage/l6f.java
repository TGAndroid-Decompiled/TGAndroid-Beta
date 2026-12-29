package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class l6f {
    public static final t4i a;
    public static final cq6 b;

    static {
        j4i.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new t4i();
        } else if (i >= 28) {
            a = new o6f();
        } else if (i >= 26) {
            a = new o6f();
        } else {
            if (i >= 24) {
                if (n6f.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new t4i();
                }
            }
            a = new t4i();
        }
        b = new cq6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r12, defpackage.vs4 r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, defpackage.ur r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6f.a(android.content.Context, vs4, android.content.res.Resources, int, java.lang.String, int, int, ur):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
