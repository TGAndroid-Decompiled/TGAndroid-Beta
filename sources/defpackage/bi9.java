package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class bi9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final ai9 c;
    public static final ai9 d;
    public static final ai9 e;
    public static final ai9 f;
    public static final ai9 g;
    public static final ai9 h;
    public static final ai9 i;
    public static final ai9 j;
    public static final ai9 k;
    public static final ai9 l;
    public static final ai9 m;
    public static final ai9 n;
    public static final ai9 o;
    public static final ai9 p;
    public static final ai9 q;
    public static final ai9 r;
    public static final ai9 s;
    public static final ai9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = ci9.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = ci9.j(linearInterpolator, 0, 240, 240, false);
        e = ci9.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = ci9.j(new k93(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = ci9.j(new k93(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = ci9.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = ci9.j(new DecelerateInterpolator(), 210, 425, 560, false);
        k93 k93Var = k93.h;
        j = ci9.j(k93Var, 0, 320, 560, false);
        k = ci9.j(k93Var, 40, 320, 560, false);
        l = ci9.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = ci9.j(k93Var, 0, 460, 560, false);
        n = ci9.j(k93Var, 0, 325, 560, false);
        o = ci9.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = ci9.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = ci9.j(k93Var, 60, 320, 560, false);
        r = ci9.j(k93Var, 90, 380, 560, false);
        s = ci9.j(k93Var, 110, 440, 560, false);
        t = ci9.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
