package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class hh9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final gh9 c;
    public static final gh9 d;
    public static final gh9 e;
    public static final gh9 f;
    public static final gh9 g;
    public static final gh9 h;
    public static final gh9 i;
    public static final gh9 j;
    public static final gh9 k;
    public static final gh9 l;
    public static final gh9 m;
    public static final gh9 n;
    public static final gh9 o;
    public static final gh9 p;
    public static final gh9 q;
    public static final gh9 r;
    public static final gh9 s;
    public static final gh9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = ih9.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = ih9.j(linearInterpolator, 0, 240, 240, false);
        e = ih9.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = ih9.j(new i83(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = ih9.j(new i83(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = ih9.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = ih9.j(new DecelerateInterpolator(), 210, 425, 560, false);
        i83 i83Var = i83.h;
        j = ih9.j(i83Var, 0, 320, 560, false);
        k = ih9.j(i83Var, 40, 320, 560, false);
        l = ih9.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = ih9.j(i83Var, 0, 460, 560, false);
        n = ih9.j(i83Var, 0, 325, 560, false);
        o = ih9.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = ih9.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = ih9.j(i83Var, 60, 320, 560, false);
        r = ih9.j(i83Var, 90, 380, 560, false);
        s = ih9.j(i83Var, 110, 440, 560, false);
        t = ih9.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
