package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class f52 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final k97 b;
    public final boolean c;
    public final ViewGroup d;
    public final be9 e;

    public f52(be9 be9Var, ViewGroup viewGroup, k97 k97Var, boolean z, byte b) {
        this.a = b;
        this.e = be9Var;
        this.d = viewGroup;
        this.b = k97Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        be9 be9Var = this.e;
        ViewGroup viewGroup = this.d;
        k97 k97Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                hma hmaVar = (hma) viewGroup;
                hmaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                g52 g52Var = (g52) be9Var;
                yj4 yj4Var = g52Var.I;
                h52 h52Var = g52Var.Y;
                if (h52Var.d.h2.M()) {
                    int f1 = k97Var.f1();
                    yj4Var.a = k97.B0(k97Var.k);
                    yj4Var.b = f1;
                    hmaVar.b(h52Var.i0.containsKey(yj4Var), z);
                } else {
                    hmaVar.b(false, z);
                }
                return true;
            case 1:
                sh3 sh3Var = (sh3) viewGroup;
                sh3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                gk4 gk4Var = ((zj4) be9Var).c;
                if (gk4Var.p0.v()) {
                    yj4 yj4Var2 = gk4Var.T;
                    int f12 = k97Var.f1();
                    yj4Var2.a = k97.B0(k97Var.k);
                    yj4Var2.b = f12;
                    sh3Var.d0(gk4Var.p0.e(gk4Var.T), z);
                } else {
                    sh3Var.d0(false, z);
                }
                return true;
            case 2:
                hma hmaVar2 = (hma) viewGroup;
                hmaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                gk4 gk4Var2 = ((bk4) be9Var).w;
                if (gk4Var2.p0.v()) {
                    yj4 yj4Var3 = gk4Var2.T;
                    int f13 = k97Var.f1();
                    yj4Var3.a = k97.B0(k97Var.k);
                    yj4Var3.b = f13;
                    hmaVar2.b(gk4Var2.p0.e(gk4Var2.T), z);
                } else {
                    hmaVar2.b(false, z);
                }
                return true;
            case 3:
                cma cmaVar = (cma) viewGroup;
                cmaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                gk4 gk4Var3 = ((bk4) be9Var).w;
                if (gk4Var3.p0.v()) {
                    yj4 yj4Var4 = gk4Var3.T;
                    int f14 = k97Var.f1();
                    yj4Var4.a = k97.B0(k97Var.k);
                    yj4Var4.b = f14;
                    cmaVar.e(gk4Var3.p0.e(gk4Var3.T), z);
                } else {
                    cmaVar.e(false, z);
                }
                return true;
            default:
                kma kmaVar = (kma) viewGroup;
                kmaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                gk4 gk4Var4 = ((dk4) be9Var).w;
                if (gk4Var4.p0.v()) {
                    yj4 yj4Var5 = gk4Var4.T;
                    int f15 = k97Var.f1();
                    yj4Var5.a = k97.B0(k97Var.k);
                    yj4Var5.b = f15;
                    kmaVar.f(gk4Var4.p0.e(gk4Var4.T), z);
                } else {
                    kmaVar.f(false, z);
                }
                return true;
        }
    }
}
