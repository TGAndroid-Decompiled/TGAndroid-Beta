package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class ti6 implements Runnable {
    public final byte a;
    public final e44 b;
    public final ji6 c;

    public ti6(byte b, e44 e44Var, ji6 ji6Var) {
        this.a = b;
        this.b = e44Var;
        this.c = ji6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ji6 ji6Var = this.c;
        e44 e44Var = this.b;
        switch (b) {
            case 0:
                int i = ji6.G;
                ji6Var.a();
                gl.e3(new ti6((byte) 1, e44Var, ji6Var), 150L);
                return;
            default:
                ui6 ui6Var = (ui6) e44Var.b;
                ui6Var.h(null);
                RadialProgressView radialProgressView = ui6Var.h0.O.d;
                RadialProgressView radialProgressView2 = ji6Var.h.d;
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
