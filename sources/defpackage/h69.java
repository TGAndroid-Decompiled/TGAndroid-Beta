package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class h69 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final g69 c;
    public static final g69 d;
    public static final g69 e;
    public static final g69 f;
    public static final g69 g;
    public static final g69 h;
    public static final g69 i;
    public static final g69 j;
    public static final g69 k;
    public static final g69 l;
    public static final g69 m;
    public static final g69 n;
    public static final g69 o;
    public static final g69 p;
    public static final g69 q;
    public static final g69 r;
    public static final g69 s;
    public static final g69 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = i69.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = i69.j(linearInterpolator, 0, 240, 240, false);
        e = i69.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = i69.j(new t43(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = i69.j(new t43(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = i69.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = i69.j(new DecelerateInterpolator(), 210, 425, 560, false);
        t43 t43Var = t43.h;
        j = i69.j(t43Var, 0, 320, 560, false);
        k = i69.j(t43Var, 40, 320, 560, false);
        l = i69.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = i69.j(t43Var, 0, 460, 560, false);
        n = i69.j(t43Var, 0, 325, 560, false);
        o = i69.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = i69.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = i69.j(t43Var, 60, 320, 560, false);
        r = i69.j(t43Var, 90, 380, 560, false);
        s = i69.j(t43Var, 110, 440, 560, false);
        t = i69.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
