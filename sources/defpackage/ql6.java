package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class ql6 implements Runnable {
    public final byte a;
    public final nz3 b;
    public final fl6 c;

    public ql6(byte b, nz3 nz3Var, fl6 fl6Var) {
        this.a = b;
        this.b = nz3Var;
        this.c = fl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fl6 fl6Var = this.c;
        nz3 nz3Var = this.b;
        switch (b) {
            case 0:
                int i = fl6.G;
                fl6Var.a();
                ol.e3(new ql6((byte) 1, nz3Var, fl6Var), 150L);
                return;
            default:
                rl6 rl6Var = (rl6) nz3Var.b;
                rl6Var.h(null);
                RadialProgressView radialProgressView = rl6Var.h0.O.d;
                RadialProgressView radialProgressView2 = fl6Var.h.d;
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
