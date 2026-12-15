package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class aic {
    public static final kdf a;
    public static final gp6 b;

    static {
        adf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new kdf();
        } else if (i >= 28) {
            a = new dic();
        } else if (i >= 26) {
            a = new dic();
        } else {
            if (i >= 24) {
                if (cic.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new kdf();
                }
            }
            a = new kdf();
        }
        b = new gp6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r14, defpackage.zr4 r15, android.content.res.Resources r16, int r17, java.lang.String r18, int r19, int r20, defpackage.ir r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aic.a(android.content.Context, zr4, android.content.res.Resources, int, java.lang.String, int, int, ir):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
