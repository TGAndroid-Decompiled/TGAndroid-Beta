package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
public abstract class jpf {
    public static cx4 e(cx4[] cx4VarArr, int i) {
        int i2;
        boolean z;
        int i3;
        if ((i & 1) == 0) {
            i2 = 400;
        } else {
            i2 = 700;
        }
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        cx4 cx4Var = null;
        int i4 = Integer.MAX_VALUE;
        for (cx4 cx4Var2 : cx4VarArr) {
            int abs = Math.abs(cx4Var2.c - i2) << 1;
            if (cx4Var2.d == z) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            int i5 = abs + i3;
            if (cx4Var == null || i4 > i5) {
                cx4Var = cx4Var2;
                i4 = i5;
            }
        }
        return cx4Var;
    }

    public abstract Typeface a(Context context, yw4 yw4Var, Resources resources, int i);

    public abstract Typeface b(Context context, cx4[] cx4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = lpf.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (lpf.a(c, resources, i)) {
                typeface = Typeface.createFromFile(c.getPath());
            }
        } catch (RuntimeException unused) {
        } catch (Throwable th) {
            c.delete();
            throw th;
        }
        c.delete();
        return typeface;
    }
}
