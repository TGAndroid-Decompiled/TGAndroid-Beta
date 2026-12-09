package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class o99 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final n99 c;
    public static final n99 d;
    public static final n99 e;
    public static final n99 f;
    public static final n99 g;
    public static final n99 h;
    public static final n99 i;
    public static final n99 j;
    public static final n99 k;
    public static final n99 l;
    public static final n99 m;
    public static final n99 n;
    public static final n99 o;
    public static final n99 p;
    public static final n99 q;
    public static final n99 r;
    public static final n99 s;
    public static final n99 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = p99.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = p99.j(linearInterpolator, 0, 240, 240, false);
        e = p99.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = p99.j(new t63(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = p99.j(new t63(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = p99.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = p99.j(new DecelerateInterpolator(), 210, 425, 560, false);
        t63 t63Var = t63.h;
        j = p99.j(t63Var, 0, 320, 560, false);
        k = p99.j(t63Var, 40, 320, 560, false);
        l = p99.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = p99.j(t63Var, 0, 460, 560, false);
        n = p99.j(t63Var, 0, 325, 560, false);
        o = p99.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = p99.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = p99.j(t63Var, 60, 320, 560, false);
        r = p99.j(t63Var, 90, 380, 560, false);
        s = p99.j(t63Var, 110, 440, 560, false);
        t = p99.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
