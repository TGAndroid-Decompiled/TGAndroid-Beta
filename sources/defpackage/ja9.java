package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class ja9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final ia9 c;
    public static final ia9 d;
    public static final ia9 e;
    public static final ia9 f;
    public static final ia9 g;
    public static final ia9 h;
    public static final ia9 i;
    public static final ia9 j;
    public static final ia9 k;
    public static final ia9 l;
    public static final ia9 m;
    public static final ia9 n;
    public static final ia9 o;
    public static final ia9 p;
    public static final ia9 q;
    public static final ia9 r;
    public static final ia9 s;
    public static final ia9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = ka9.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = ka9.j(linearInterpolator, 0, 240, 240, false);
        e = ka9.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = ka9.j(new f73(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = ka9.j(new f73(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = ka9.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = ka9.j(new DecelerateInterpolator(), 210, 425, 560, false);
        f73 f73Var = f73.h;
        j = ka9.j(f73Var, 0, 320, 560, false);
        k = ka9.j(f73Var, 40, 320, 560, false);
        l = ka9.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = ka9.j(f73Var, 0, 460, 560, false);
        n = ka9.j(f73Var, 0, 325, 560, false);
        o = ka9.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = ka9.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = ka9.j(f73Var, 60, 320, 560, false);
        r = ka9.j(f73Var, 90, 380, 560, false);
        s = ka9.j(f73Var, 110, 440, 560, false);
        t = ka9.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
