package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
public abstract class rqf {
    public static ex4 e(ex4[] ex4VarArr, int i) {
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
        ex4 ex4Var = null;
        int i4 = Integer.MAX_VALUE;
        for (ex4 ex4Var2 : ex4VarArr) {
            int abs = Math.abs(ex4Var2.c - i2) << 1;
            if (ex4Var2.d == z) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            int i5 = abs + i3;
            if (ex4Var == null || i4 > i5) {
                ex4Var = ex4Var2;
                i4 = i5;
            }
        }
        return ex4Var;
    }

    public abstract Typeface a(Context context, ax4 ax4Var, Resources resources, int i);

    public abstract Typeface b(Context context, ex4[] ex4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = sqf.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (sqf.a(c, resources, i)) {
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
