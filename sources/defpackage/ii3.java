package defpackage;

import android.opengl.EGLDisplay;
public final class ii3 implements oyc {
    public final byte a;
    public final mi3 b;

    public ii3(mi3 mi3Var, byte b) {
        this.a = b;
        this.b = mi3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mi3 mi3Var = this.b;
        switch (b) {
            case 0:
                mi3Var.getClass();
                try {
                    re3 re3Var = mi3Var.d;
                    re3Var.getClass();
                    try {
                        ag0 ag0Var = (ag0) re3Var.d;
                        if (ag0Var != null) {
                            ag0Var.c();
                        }
                    } catch (n85 e) {
                        v0e.e("CompositorGlProgram", "Error releasing GL Program", e);
                    }
                    mi3Var.h.b();
                    c0e.l(mi3Var.m, mi3Var.n);
                    return;
                } catch (n85 e2) {
                    v0e.e("DefaultVideoCompositor", "Error releasing GL resources", e2);
                    return;
                }
            case 1:
                mi3Var.c();
                return;
            default:
                EGLDisplay p = c0e.p();
                mi3Var.m = p;
                mi3Var.n = c0e.i(mi3Var.c.b(p, 2, c0e.a), mi3Var.m);
                return;
        }
    }
}
