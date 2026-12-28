package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class no6 implements Runnable {
    public final byte a;
    public final ae3 b;
    public final eo6 c;

    public no6(byte b, ae3 ae3Var, eo6 eo6Var) {
        this.a = b;
        this.b = ae3Var;
        this.c = eo6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eo6 eo6Var = this.c;
        ae3 ae3Var = this.b;
        switch (b) {
            case 0:
                int i = eo6.J;
                eo6Var.a();
                nm.i3(new no6((byte) 1, ae3Var, eo6Var), 150L);
                return;
            default:
                oo6 oo6Var = (oo6) ae3Var.b;
                oo6Var.h(null);
                RadialProgressView radialProgressView = oo6Var.m0.R.d;
                RadialProgressView radialProgressView2 = eo6Var.h.d;
                radialProgressView.getClass();
                radialProgressView.a = radialProgressView2.a;
                radialProgressView.b = radialProgressView2.b;
                radialProgressView.L = radialProgressView2.L;
                radialProgressView.M = radialProgressView2.M;
                radialProgressView.N = radialProgressView2.N;
                radialProgressView.c = radialProgressView2.c;
                radialProgressView.n = radialProgressView2.n;
                radialProgressView.e = radialProgressView2.e;
                radialProgressView.H = radialProgressView2.H;
                radialProgressView.J = radialProgressView2.J;
                radialProgressView.K = radialProgressView2.K;
                radialProgressView.d = radialProgressView2.d;
                radialProgressView.I = radialProgressView2.I;
                radialProgressView.b(85L);
                return;
        }
    }
}
