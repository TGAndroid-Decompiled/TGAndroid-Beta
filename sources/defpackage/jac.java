package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class jac {
    public static final o4f a;
    public static final oj6 b;

    static {
        o3f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new o4f();
        } else if (i >= 28) {
            a = new mac();
        } else if (i >= 26) {
            a = new mac();
        } else {
            if (i >= 24) {
                if (lac.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new o4f();
                }
            }
            a = new o4f();
        }
        b = new oj6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r12, defpackage.zo4 r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, defpackage.iq r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jac.a(android.content.Context, zo4, android.content.res.Resources, int, java.lang.String, int, int, iq):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
