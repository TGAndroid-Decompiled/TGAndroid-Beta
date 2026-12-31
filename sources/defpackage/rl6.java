package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class rl6 implements Runnable {
    public final byte a;
    public final b93 b;
    public final il6 c;

    public rl6(byte b, b93 b93Var, il6 il6Var) {
        this.a = b;
        this.b = b93Var;
        this.c = il6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        il6 il6Var = this.c;
        b93 b93Var = this.b;
        switch (b) {
            case 0:
                int i = il6.J;
                il6Var.a();
                pm.i3(new rl6((byte) 1, b93Var, il6Var), 150L);
                return;
            default:
                sl6 sl6Var = (sl6) b93Var.a;
                sl6Var.h(null);
                RadialProgressView radialProgressView = sl6Var.n0.R.d;
                RadialProgressView radialProgressView2 = il6Var.h.d;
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
