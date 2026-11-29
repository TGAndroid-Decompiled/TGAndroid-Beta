package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class pj6 implements Runnable {
    public final byte a;
    public final ci4 b;
    public final gj6 c;

    public pj6(byte b, ci4 ci4Var, gj6 gj6Var) {
        this.a = b;
        this.b = ci4Var;
        this.c = gj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gj6 gj6Var = this.c;
        ci4 ci4Var = this.b;
        switch (b) {
            case 0:
                int i = gj6.G;
                gj6Var.a();
                hm.d3(new pj6((byte) 1, ci4Var, gj6Var), 150L);
                return;
            default:
                qj6 qj6Var = (qj6) ci4Var.b;
                qj6Var.h(null);
                RadialProgressView radialProgressView = qj6Var.h0.O.d;
                RadialProgressView radialProgressView2 = gj6Var.h.d;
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
