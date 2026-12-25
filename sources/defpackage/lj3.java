package defpackage;

import android.opengl.EGLDisplay;
public final class lj3 implements nzc {
    public final byte a;
    public final pj3 b;

    public lj3(pj3 pj3Var, byte b) {
        this.a = b;
        this.b = pj3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pj3 pj3Var = this.b;
        switch (b) {
            case 0:
                pj3Var.getClass();
                try {
                    z63 z63Var = pj3Var.d;
                    z63Var.getClass();
                    try {
                        bh0 bh0Var = (bh0) z63Var.d;
                        if (bh0Var != null) {
                            bh0Var.c();
                        }
                    } catch (u95 e) {
                        b2e.e("CompositorGlProgram", "Error releasing GL Program", e);
                    }
                    pj3Var.h.b();
                    i1e.l(pj3Var.m, pj3Var.n);
                    return;
                } catch (u95 e2) {
                    b2e.e("DefaultVideoCompositor", "Error releasing GL resources", e2);
                    return;
                }
            case 1:
                pj3Var.c();
                return;
            default:
                EGLDisplay p = i1e.p();
                pj3Var.m = p;
                pj3Var.n = i1e.i(pj3Var.c.n(p, 2, i1e.a), pj3Var.m);
                return;
        }
    }
}
