package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class j89 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final i89 c;
    public static final i89 d;
    public static final i89 e;
    public static final i89 f;
    public static final i89 g;
    public static final i89 h;
    public static final i89 i;
    public static final i89 j;
    public static final i89 k;
    public static final i89 l;
    public static final i89 m;
    public static final i89 n;
    public static final i89 o;
    public static final i89 p;
    public static final i89 q;
    public static final i89 r;
    public static final i89 s;
    public static final i89 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = k89.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = k89.j(linearInterpolator, 0, 240, 240, false);
        e = k89.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = k89.j(new n63(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = k89.j(new n63(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = k89.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = k89.j(new DecelerateInterpolator(), 210, 425, 560, false);
        n63 n63Var = n63.h;
        j = k89.j(n63Var, 0, 320, 560, false);
        k = k89.j(n63Var, 40, 320, 560, false);
        l = k89.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = k89.j(n63Var, 0, 460, 560, false);
        n = k89.j(n63Var, 0, 325, 560, false);
        o = k89.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = k89.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = k89.j(n63Var, 60, 320, 560, false);
        r = k89.j(n63Var, 90, 380, 560, false);
        s = k89.j(n63Var, 110, 440, 560, false);
        t = k89.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
