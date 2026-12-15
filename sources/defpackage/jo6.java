package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class jo6 implements Runnable {
    public final byte a;
    public final pd3 b;
    public final ao6 c;

    public jo6(byte b, pd3 pd3Var, ao6 ao6Var) {
        this.a = b;
        this.b = pd3Var;
        this.c = ao6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ao6 ao6Var = this.c;
        pd3 pd3Var = this.b;
        switch (b) {
            case 0:
                int i = ao6.G;
                ao6Var.a();
                bm.g3(new jo6((byte) 1, pd3Var, ao6Var), 150L);
                return;
            default:
                ko6 ko6Var = (ko6) pd3Var.b;
                ko6Var.h(null);
                RadialProgressView radialProgressView = ko6Var.h0.O.d;
                RadialProgressView radialProgressView2 = ao6Var.h.d;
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
