package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
public abstract class uac {
    public static final a5f a;
    public static final jk6 b;

    static {
        a4f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new a5f();
        } else if (i >= 28) {
            a = new xac();
        } else if (i >= 26) {
            a = new xac();
        } else {
            if (i >= 24) {
                if (wac.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new a5f();
                }
            }
            a = new a5f();
        }
        b = new jk6(16);
        Trace.endSection();
    }

    public static android.graphics.Typeface a(android.content.Context r12, defpackage.ep4 r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, defpackage.ir r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uac.a(android.content.Context, ep4, android.content.res.Resources, int, java.lang.String, int, int, ir):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
