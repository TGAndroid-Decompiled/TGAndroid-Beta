package defpackage;

import android.view.animation.OvershootInterpolator;
public abstract class fp {
    public static final OvershootInterpolator a = new OvershootInterpolator(1.9f);
    public static final dp b = new dp("alpha", (byte) 0);
    public static final bo c;
    public static final dp d;
    public static final dp e;
    public static final bo f;
    public static final bo g;
    public static final bo h;

    static {
        new dp("color", (byte) 1);
        c = new bo("currentAlpha", (byte) 1);
        d = new dp("alpha", (byte) 2);
        e = new dp("alpha", (byte) 3);
        f = new bo("animationProgress", (byte) 2);
        g = new bo("animationValue", (byte) 3);
        h = new bo("clipProgress", (byte) 4);
    }
}
