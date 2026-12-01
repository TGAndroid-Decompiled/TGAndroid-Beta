package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class u59 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final t59 c;
    public static final t59 d;
    public static final t59 e;
    public static final t59 f;
    public static final t59 g;
    public static final t59 h;
    public static final t59 i;
    public static final t59 j;
    public static final t59 k;
    public static final t59 l;
    public static final t59 m;
    public static final t59 n;
    public static final t59 o;
    public static final t59 p;
    public static final t59 q;
    public static final t59 r;
    public static final t59 s;
    public static final t59 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = v59.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = v59.j(linearInterpolator, 0, 240, 240, false);
        e = v59.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = v59.j(new q53(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = v59.j(new q53(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = v59.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = v59.j(new DecelerateInterpolator(), 210, 425, 560, false);
        q53 q53Var = q53.h;
        j = v59.j(q53Var, 0, 320, 560, false);
        k = v59.j(q53Var, 40, 320, 560, false);
        l = v59.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = v59.j(q53Var, 0, 460, 560, false);
        n = v59.j(q53Var, 0, 325, 560, false);
        o = v59.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = v59.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = v59.j(q53Var, 60, 320, 560, false);
        r = v59.j(q53Var, 90, 380, 560, false);
        s = v59.j(q53Var, 110, 440, 560, false);
        t = v59.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
