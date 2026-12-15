package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class ma9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final la9 c;
    public static final la9 d;
    public static final la9 e;
    public static final la9 f;
    public static final la9 g;
    public static final la9 h;
    public static final la9 i;
    public static final la9 j;
    public static final la9 k;
    public static final la9 l;
    public static final la9 m;
    public static final la9 n;
    public static final la9 o;
    public static final la9 p;
    public static final la9 q;
    public static final la9 r;
    public static final la9 s;
    public static final la9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = na9.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = na9.j(linearInterpolator, 0, 240, 240, false);
        e = na9.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = na9.j(new f73(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = na9.j(new f73(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = na9.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = na9.j(new DecelerateInterpolator(), 210, 425, 560, false);
        f73 f73Var = f73.h;
        j = na9.j(f73Var, 0, 320, 560, false);
        k = na9.j(f73Var, 40, 320, 560, false);
        l = na9.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = na9.j(f73Var, 0, 460, 560, false);
        n = na9.j(f73Var, 0, 325, 560, false);
        o = na9.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = na9.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = na9.j(f73Var, 60, 320, 560, false);
        r = na9.j(f73Var, 90, 380, 560, false);
        s = na9.j(f73Var, 110, 440, 560, false);
        t = na9.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
