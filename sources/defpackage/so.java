package defpackage;

import android.view.animation.OvershootInterpolator;
public abstract class so {
    public static final OvershootInterpolator a = new OvershootInterpolator(1.9f);
    public static final qo b = new qo("alpha", (byte) 0);
    public static final on c;
    public static final qo d;
    public static final qo e;
    public static final on f;
    public static final on g;
    public static final on h;

    static {
        new qo("color", (byte) 1);
        c = new on("currentAlpha", (byte) 1);
        d = new qo("alpha", (byte) 2);
        e = new qo("alpha", (byte) 3);
        f = new on("animationProgress", (byte) 2);
        g = new on("animationValue", (byte) 3);
        h = new on("clipProgress", (byte) 4);
    }
}
