package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class a89 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final z79 c;
    public static final z79 d;
    public static final z79 e;
    public static final z79 f;
    public static final z79 g;
    public static final z79 h;
    public static final z79 i;
    public static final z79 j;
    public static final z79 k;
    public static final z79 l;
    public static final z79 m;
    public static final z79 n;
    public static final z79 o;
    public static final z79 p;
    public static final z79 q;
    public static final z79 r;
    public static final z79 s;
    public static final z79 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = b89.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = b89.j(linearInterpolator, 0, 240, 240, false);
        e = b89.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = b89.j(new j63(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = b89.j(new j63(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = b89.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = b89.j(new DecelerateInterpolator(), 210, 425, 560, false);
        j63 j63Var = j63.h;
        j = b89.j(j63Var, 0, 320, 560, false);
        k = b89.j(j63Var, 40, 320, 560, false);
        l = b89.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = b89.j(j63Var, 0, 460, 560, false);
        n = b89.j(j63Var, 0, 325, 560, false);
        o = b89.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = b89.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = b89.j(j63Var, 60, 320, 560, false);
        r = b89.j(j63Var, 90, 380, 560, false);
        s = b89.j(j63Var, 110, 440, 560, false);
        t = b89.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
