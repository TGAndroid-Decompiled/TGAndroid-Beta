package defpackage;

import android.view.animation.OvershootInterpolator;
public abstract class hp {
    public static final OvershootInterpolator a = new OvershootInterpolator(1.9f);
    public static final fp b = new fp("alpha", (byte) 0);
    public static final eo c;
    public static final fp d;
    public static final fp e;
    public static final eo f;
    public static final eo g;
    public static final eo h;

    static {
        new fp("color", (byte) 1);
        c = new eo("currentAlpha", (byte) 1);
        d = new fp("alpha", (byte) 2);
        e = new fp("alpha", (byte) 3);
        f = new eo("animationProgress", (byte) 2);
        g = new eo("animationValue", (byte) 3);
        h = new eo("clipProgress", (byte) 4);
    }
}
