package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class v99 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final u99 c;
    public static final u99 d;
    public static final u99 e;
    public static final u99 f;
    public static final u99 g;
    public static final u99 h;
    public static final u99 i;
    public static final u99 j;
    public static final u99 k;
    public static final u99 l;
    public static final u99 m;
    public static final u99 n;
    public static final u99 o;
    public static final u99 p;
    public static final u99 q;
    public static final u99 r;
    public static final u99 s;
    public static final u99 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = w99.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = w99.j(linearInterpolator, 0, 240, 240, false);
        e = w99.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = w99.j(new h63(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = w99.j(new h63(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = w99.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = w99.j(new DecelerateInterpolator(), 210, 425, 560, false);
        h63 h63Var = h63.h;
        j = w99.j(h63Var, 0, 320, 560, false);
        k = w99.j(h63Var, 40, 320, 560, false);
        l = w99.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = w99.j(h63Var, 0, 460, 560, false);
        n = w99.j(h63Var, 0, 325, 560, false);
        o = w99.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = w99.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = w99.j(h63Var, 60, 320, 560, false);
        r = w99.j(h63Var, 90, 380, 560, false);
        s = w99.j(h63Var, 110, 440, 560, false);
        t = w99.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
