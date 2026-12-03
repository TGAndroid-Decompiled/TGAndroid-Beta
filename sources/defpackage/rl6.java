package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class rl6 implements Runnable {
    public final byte a;
    public final oz3 b;
    public final gl6 c;

    public rl6(byte b, oz3 oz3Var, gl6 gl6Var) {
        this.a = b;
        this.b = oz3Var;
        this.c = gl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gl6 gl6Var = this.c;
        oz3 oz3Var = this.b;
        switch (b) {
            case 0:
                int i = gl6.G;
                gl6Var.a();
                pl.f3(new rl6((byte) 1, oz3Var, gl6Var), 150L);
                return;
            default:
                sl6 sl6Var = (sl6) oz3Var.b;
                sl6Var.h(null);
                RadialProgressView radialProgressView = sl6Var.h0.O.d;
                RadialProgressView radialProgressView2 = gl6Var.h.d;
                radialProgressView.getClass();
                radialProgressView.a = radialProgressView2.a;
                radialProgressView.b = radialProgressView2.b;
                radialProgressView.I = radialProgressView2.I;
                radialProgressView.J = radialProgressView2.J;
                radialProgressView.K = radialProgressView2.K;
                radialProgressView.c = radialProgressView2.c;
                radialProgressView.n = radialProgressView2.n;
                radialProgressView.e = radialProgressView2.e;
                radialProgressView.E = radialProgressView2.E;
                radialProgressView.G = radialProgressView2.G;
                radialProgressView.H = radialProgressView2.H;
                radialProgressView.d = radialProgressView2.d;
                radialProgressView.F = radialProgressView2.F;
                radialProgressView.b(85L);
                return;
        }
    }
}
