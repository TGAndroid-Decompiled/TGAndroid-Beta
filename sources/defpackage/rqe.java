package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
public abstract class rqe {
    public static float a(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return iv3.b(edgeEffect);
        }
        return 0.0f;
    }

    public static float b(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return iv3.c(edgeEffect, f, f2);
        }
        hv3.a(edgeEffect, f, f2);
        return f;
    }
}
