package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class io6 implements Runnable {
    public final byte a;
    public final pd3 b;
    public final zn6 c;

    public io6(byte b, pd3 pd3Var, zn6 zn6Var) {
        this.a = b;
        this.b = pd3Var;
        this.c = zn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zn6 zn6Var = this.c;
        pd3 pd3Var = this.b;
        switch (b) {
            case 0:
                int i = zn6.G;
                zn6Var.a();
                bm.g3(new io6((byte) 1, pd3Var, zn6Var), 150L);
                return;
            default:
                jo6 jo6Var = (jo6) pd3Var.b;
                jo6Var.h(null);
                RadialProgressView radialProgressView = jo6Var.h0.O.d;
                RadialProgressView radialProgressView2 = zn6Var.h.d;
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
