package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class vk6 implements Runnable {
    public final byte a;
    public final sq3 b;
    public final kk6 c;

    public vk6(byte b, sq3 sq3Var, kk6 kk6Var) {
        this.a = b;
        this.b = sq3Var;
        this.c = kk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kk6 kk6Var = this.c;
        sq3 sq3Var = this.b;
        switch (b) {
            case 0:
                int i = kk6.G;
                kk6Var.a();
                gl.e3(new vk6((byte) 1, sq3Var, kk6Var), 150L);
                return;
            default:
                wk6 wk6Var = (wk6) sq3Var.a;
                wk6Var.h(null);
                RadialProgressView radialProgressView = wk6Var.h0.O.d;
                RadialProgressView radialProgressView2 = kk6Var.h.d;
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
