package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class st6 implements Runnable {
    public final byte a;
    public final ah3 b;
    public final it6 c;

    public st6(byte b, ah3 ah3Var, it6 it6Var) {
        this.a = b;
        this.b = ah3Var;
        this.c = it6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        it6 it6Var = this.c;
        ah3 ah3Var = this.b;
        switch (b) {
            case 0:
                int i = it6.J;
                it6Var.a();
                cm.g3(new st6((byte) 1, ah3Var, it6Var), 150L);
                return;
            default:
                tt6 tt6Var = (tt6) ah3Var.a;
                tt6Var.h(null);
                RadialProgressView radialProgressView = tt6Var.k0.R.d;
                RadialProgressView radialProgressView2 = it6Var.h.d;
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
