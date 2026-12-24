package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class bj9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final aj9 c;
    public static final aj9 d;
    public static final aj9 e;
    public static final aj9 f;
    public static final aj9 g;
    public static final aj9 h;
    public static final aj9 i;
    public static final aj9 j;
    public static final aj9 k;
    public static final aj9 l;
    public static final aj9 m;
    public static final aj9 n;
    public static final aj9 o;
    public static final aj9 p;
    public static final aj9 q;
    public static final aj9 r;
    public static final aj9 s;
    public static final aj9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = cj9.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = cj9.j(linearInterpolator, 0, 240, 240, false);
        e = cj9.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = cj9.j(new m93(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = cj9.j(new m93(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = cj9.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = cj9.j(new DecelerateInterpolator(), 210, 425, 560, false);
        m93 m93Var = m93.h;
        j = cj9.j(m93Var, 0, 320, 560, false);
        k = cj9.j(m93Var, 40, 320, 560, false);
        l = cj9.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = cj9.j(m93Var, 0, 460, 560, false);
        n = cj9.j(m93Var, 0, 325, 560, false);
        o = cj9.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = cj9.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = cj9.j(m93Var, 60, 320, 560, false);
        r = cj9.j(m93Var, 90, 380, 560, false);
        s = cj9.j(m93Var, 110, 440, 560, false);
        t = cj9.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
