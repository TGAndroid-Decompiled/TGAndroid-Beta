package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class hfc {
    public static final jaf a;
    public static final vm6 b;

    static {
        x9f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new jaf();
        } else if (i >= 28) {
            a = new kfc();
        } else if (i >= 26) {
            a = new kfc();
        } else {
            if (i >= 24) {
                if (jfc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new jaf();
                }
            }
            a = new jaf();
        }
        b = new vm6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r12, defpackage.dr4 r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, defpackage.vq r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hfc.a(android.content.Context, dr4, android.content.res.Resources, int, java.lang.String, int, int, vq):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
