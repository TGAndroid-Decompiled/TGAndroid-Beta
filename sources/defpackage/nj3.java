package defpackage;

import android.opengl.EGLDisplay;
public final class nj3 implements z0d {
    public final byte a;
    public final rj3 b;

    public nj3(rj3 rj3Var, byte b) {
        this.a = b;
        this.b = rj3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rj3 rj3Var = this.b;
        switch (b) {
            case 0:
                rj3Var.getClass();
                try {
                    b73 b73Var = rj3Var.d;
                    b73Var.getClass();
                    try {
                        bh0 bh0Var = (bh0) b73Var.d;
                        if (bh0Var != null) {
                            bh0Var.c();
                        }
                    } catch (w95 e) {
                        j3e.e("CompositorGlProgram", "Error releasing GL Program", e);
                    }
                    rj3Var.h.b();
                    q2e.l(rj3Var.m, rj3Var.n);
                    return;
                } catch (w95 e2) {
                    j3e.e("DefaultVideoCompositor", "Error releasing GL resources", e2);
                    return;
                }
            case 1:
                rj3Var.c();
                return;
            default:
                EGLDisplay p = q2e.p();
                rj3Var.m = p;
                rj3Var.n = q2e.i(rj3Var.c.n(p, 2, q2e.a), rj3Var.m);
                return;
        }
    }
}
