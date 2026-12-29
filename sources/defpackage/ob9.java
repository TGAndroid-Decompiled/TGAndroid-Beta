package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class ob9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final nb9 c;
    public static final nb9 d;
    public static final nb9 e;
    public static final nb9 f;
    public static final nb9 g;
    public static final nb9 h;
    public static final nb9 i;
    public static final nb9 j;
    public static final nb9 k;
    public static final nb9 l;
    public static final nb9 m;
    public static final nb9 n;
    public static final nb9 o;
    public static final nb9 p;
    public static final nb9 q;
    public static final nb9 r;
    public static final nb9 s;
    public static final nb9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = pb9.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = pb9.j(linearInterpolator, 0, 240, 240, false);
        e = pb9.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = pb9.j(new i63(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = pb9.j(new i63(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = pb9.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = pb9.j(new DecelerateInterpolator(), 210, 425, 560, false);
        i63 i63Var = i63.h;
        j = pb9.j(i63Var, 0, 320, 560, false);
        k = pb9.j(i63Var, 40, 320, 560, false);
        l = pb9.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = pb9.j(i63Var, 0, 460, 560, false);
        n = pb9.j(i63Var, 0, 325, 560, false);
        o = pb9.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = pb9.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = pb9.j(i63Var, 60, 320, 560, false);
        r = pb9.j(i63Var, 90, 380, 560, false);
        s = pb9.j(i63Var, 110, 440, 560, false);
        t = pb9.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
