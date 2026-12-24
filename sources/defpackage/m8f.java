package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
public abstract class m8f {
    public static float a(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return b04.b(edgeEffect);
        }
        return 0.0f;
    }

    public static float b(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return b04.c(edgeEffect, f, f2);
        }
        a04.a(edgeEffect, f, f2);
        return f;
    }
}
