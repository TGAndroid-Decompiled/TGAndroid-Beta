package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class v49 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final u49 c;
    public static final u49 d;
    public static final u49 e;
    public static final u49 f;
    public static final u49 g;
    public static final u49 h;
    public static final u49 i;
    public static final u49 j;
    public static final u49 k;
    public static final u49 l;
    public static final u49 m;
    public static final u49 n;
    public static final u49 o;
    public static final u49 p;
    public static final u49 q;
    public static final u49 r;
    public static final u49 s;
    public static final u49 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = w49.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = w49.j(linearInterpolator, 0, 240, 240, false);
        e = w49.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = w49.j(new v43(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = w49.j(new v43(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = w49.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = w49.j(new DecelerateInterpolator(), 210, 425, 560, false);
        v43 v43Var = v43.h;
        j = w49.j(v43Var, 0, 320, 560, false);
        k = w49.j(v43Var, 40, 320, 560, false);
        l = w49.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = w49.j(v43Var, 0, 460, 560, false);
        n = w49.j(v43Var, 0, 325, 560, false);
        o = w49.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = w49.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = w49.j(v43Var, 60, 320, 560, false);
        r = w49.j(v43Var, 90, 380, 560, false);
        s = w49.j(v43Var, 110, 440, 560, false);
        t = w49.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}
