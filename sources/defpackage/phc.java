package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class phc {
    public static final wcf a;
    public static final bp6 b;

    static {
        mcf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new wcf();
        } else if (i >= 28) {
            a = new shc();
        } else if (i >= 26) {
            a = new shc();
        } else {
            if (i >= 24) {
                if (rhc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new wcf();
                }
            }
            a = new wcf();
        }
        b = new bp6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r12, defpackage.wr4 r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, defpackage.ir r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.phc.a(android.content.Context, wr4, android.content.res.Resources, int, java.lang.String, int, int, ir):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
