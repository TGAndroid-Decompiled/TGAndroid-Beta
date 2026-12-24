package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class ap6 implements Runnable {
    public final byte a;
    public final en4 b;
    public final po6 c;

    public ap6(byte b, en4 en4Var, po6 po6Var) {
        this.a = b;
        this.b = en4Var;
        this.c = po6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        po6 po6Var = this.c;
        en4 en4Var = this.b;
        switch (b) {
            case 0:
                int i = po6.G;
                po6Var.a();
                bm.h3(new ap6((byte) 1, en4Var, po6Var), 150L);
                return;
            default:
                bp6 bp6Var = (bp6) en4Var.b;
                bp6Var.h(null);
                RadialProgressView radialProgressView = bp6Var.j0.O.d;
                RadialProgressView radialProgressView2 = po6Var.h.d;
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
