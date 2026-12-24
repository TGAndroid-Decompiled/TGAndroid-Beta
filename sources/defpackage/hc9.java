package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class hc9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final gc9 c;
    public static final gc9 d;
    public static final gc9 e;
    public static final gc9 f;
    public static final gc9 g;
    public static final gc9 h;
    public static final gc9 i;
    public static final gc9 j;
    public static final gc9 k;
    public static final gc9 l;
    public static final gc9 m;
    public static final gc9 n;
    public static final gc9 o;
    public static final gc9 p;
    public static final gc9 q;
    public static final gc9 r;
    public static final gc9 s;
    public static final gc9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = ic9.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = ic9.j(linearInterpolator, 0, 240, 240, false);
        e = ic9.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = ic9.j(new a73(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = ic9.j(new a73(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = ic9.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = ic9.j(new DecelerateInterpolator(), 210, 425, 560, false);
        a73 a73Var = a73.h;
        j = ic9.j(a73Var, 0, 320, 560, false);
        k = ic9.j(a73Var, 40, 320, 560, false);
        l = ic9.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = ic9.j(a73Var, 0, 460, 560, false);
        n = ic9.j(a73Var, 0, 325, 560, false);
        o = ic9.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = ic9.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = ic9.j(a73Var, 60, 320, 560, false);
        r = ic9.j(a73Var, 90, 380, 560, false);
        s = ic9.j(a73Var, 110, 440, 560, false);
        t = ic9.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
