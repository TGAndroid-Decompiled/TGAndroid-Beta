package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class ip6 implements Runnable {
    public final byte a;
    public final be3 b;
    public final zo6 c;

    public ip6(byte b, be3 be3Var, zo6 zo6Var) {
        this.a = b;
        this.b = be3Var;
        this.c = zo6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zo6 zo6Var = this.c;
        be3 be3Var = this.b;
        switch (b) {
            case 0:
                int i = zo6.J;
                zo6Var.a();
                nm.i3(new ip6((byte) 1, be3Var, zo6Var), 150L);
                return;
            default:
                jp6 jp6Var = (jp6) be3Var.b;
                jp6Var.h(null);
                RadialProgressView radialProgressView = jp6Var.m0.R.d;
                RadialProgressView radialProgressView2 = zo6Var.h.d;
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
