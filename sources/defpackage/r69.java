package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class r69 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final q69 c;
    public static final q69 d;
    public static final q69 e;
    public static final q69 f;
    public static final q69 g;
    public static final q69 h;
    public static final q69 i;
    public static final q69 j;
    public static final q69 k;
    public static final q69 l;
    public static final q69 m;
    public static final q69 n;
    public static final q69 o;
    public static final q69 p;
    public static final q69 q;
    public static final q69 r;
    public static final q69 s;
    public static final q69 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = s69.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = s69.j(linearInterpolator, 0, 240, 240, false);
        e = s69.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = s69.j(new k63(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = s69.j(new k63(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = s69.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = s69.j(new DecelerateInterpolator(), 210, 425, 560, false);
        k63 k63Var = k63.h;
        j = s69.j(k63Var, 0, 320, 560, false);
        k = s69.j(k63Var, 40, 320, 560, false);
        l = s69.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = s69.j(k63Var, 0, 460, 560, false);
        n = s69.j(k63Var, 0, 325, 560, false);
        o = s69.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = s69.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = s69.j(k63Var, 60, 320, 560, false);
        r = s69.j(k63Var, 90, 380, 560, false);
        s = s69.j(k63Var, 110, 440, 560, false);
        t = s69.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
