package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class lo6 implements Runnable {
    public final byte a;
    public final pd3 b;
    public final co6 c;

    public lo6(byte b, pd3 pd3Var, co6 co6Var) {
        this.a = b;
        this.b = pd3Var;
        this.c = co6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        co6 co6Var = this.c;
        pd3 pd3Var = this.b;
        switch (b) {
            case 0:
                int i = co6.G;
                co6Var.a();
                bm.g3(new lo6((byte) 1, pd3Var, co6Var), 150L);
                return;
            default:
                mo6 mo6Var = (mo6) pd3Var.b;
                mo6Var.h(null);
                RadialProgressView radialProgressView = mo6Var.h0.O.d;
                RadialProgressView radialProgressView2 = co6Var.h.d;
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
