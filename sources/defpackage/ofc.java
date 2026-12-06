package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class ofc {
    public static final paf a;
    public static final an6 b;

    static {
        caf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new paf();
        } else if (i >= 28) {
            a = new rfc();
        } else if (i >= 26) {
            a = new rfc();
        } else {
            if (i >= 24) {
                if (qfc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new paf();
                }
            }
            a = new paf();
        }
        b = new an6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r12, defpackage.fr4 r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, defpackage.ar r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ofc.a(android.content.Context, fr4, android.content.res.Resources, int, java.lang.String, int, int, ar):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
