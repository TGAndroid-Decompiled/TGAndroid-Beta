package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class ka9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final ja9 c;
    public static final ja9 d;
    public static final ja9 e;
    public static final ja9 f;
    public static final ja9 g;
    public static final ja9 h;
    public static final ja9 i;
    public static final ja9 j;
    public static final ja9 k;
    public static final ja9 l;
    public static final ja9 m;
    public static final ja9 n;
    public static final ja9 o;
    public static final ja9 p;
    public static final ja9 q;
    public static final ja9 r;
    public static final ja9 s;
    public static final ja9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = la9.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = la9.j(linearInterpolator, 0, 240, 240, false);
        e = la9.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = la9.j(new f73(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = la9.j(new f73(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = la9.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = la9.j(new DecelerateInterpolator(), 210, 425, 560, false);
        f73 f73Var = f73.h;
        j = la9.j(f73Var, 0, 320, 560, false);
        k = la9.j(f73Var, 40, 320, 560, false);
        l = la9.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = la9.j(f73Var, 0, 460, 560, false);
        n = la9.j(f73Var, 0, 325, 560, false);
        o = la9.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = la9.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = la9.j(f73Var, 60, 320, 560, false);
        r = la9.j(f73Var, 90, 380, 560, false);
        s = la9.j(f73Var, 110, 440, 560, false);
        t = la9.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
