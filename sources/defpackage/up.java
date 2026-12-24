package defpackage;

import android.view.animation.OvershootInterpolator;
public abstract class up {
    public static final OvershootInterpolator a = new OvershootInterpolator(1.9f);
    public static final sp b = new sp("alpha", (byte) 0);
    public static final ro c;
    public static final sp d;
    public static final sp e;
    public static final ro f;
    public static final ro g;
    public static final ro h;

    static {
        new sp("color", (byte) 1);
        c = new ro("currentAlpha", (byte) 1);
        d = new sp("alpha", (byte) 2);
        e = new sp("alpha", (byte) 3);
        f = new ro("animationProgress", (byte) 2);
        g = new ro("animationValue", (byte) 3);
        h = new ro("clipProgress", (byte) 4);
    }
}
