package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class j52 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final pa7 b;
    public final boolean c;
    public final ViewGroup d;
    public final gf9 e;

    public j52(gf9 gf9Var, ViewGroup viewGroup, pa7 pa7Var, boolean z, byte b) {
        this.a = b;
        this.e = gf9Var;
        this.d = viewGroup;
        this.b = pa7Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        gf9 gf9Var = this.e;
        ViewGroup viewGroup = this.d;
        pa7 pa7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                dna dnaVar = (dna) viewGroup;
                dnaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                k52 k52Var = (k52) gf9Var;
                ck4 ck4Var = k52Var.I;
                l52 l52Var = k52Var.Y;
                if (l52Var.d.h2.M()) {
                    int f1 = pa7Var.f1();
                    ck4Var.a = pa7.B0(pa7Var.k);
                    ck4Var.b = f1;
                    dnaVar.b(l52Var.i0.containsKey(ck4Var), z);
                } else {
                    dnaVar.b(false, z);
                }
                return true;
            case 1:
                yh3 yh3Var = (yh3) viewGroup;
                yh3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                kk4 kk4Var = ((dk4) gf9Var).c;
                if (kk4Var.p0.x()) {
                    ck4 ck4Var2 = kk4Var.T;
                    int f12 = pa7Var.f1();
                    ck4Var2.a = pa7.B0(pa7Var.k);
                    ck4Var2.b = f12;
                    yh3Var.c0(kk4Var.p0.e(kk4Var.T), z);
                } else {
                    yh3Var.c0(false, z);
                }
                return true;
            case 2:
                dna dnaVar2 = (dna) viewGroup;
                dnaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                kk4 kk4Var2 = ((fk4) gf9Var).w;
                if (kk4Var2.p0.x()) {
                    ck4 ck4Var3 = kk4Var2.T;
                    int f13 = pa7Var.f1();
                    ck4Var3.a = pa7.B0(pa7Var.k);
                    ck4Var3.b = f13;
                    dnaVar2.b(kk4Var2.p0.e(kk4Var2.T), z);
                } else {
                    dnaVar2.b(false, z);
                }
                return true;
            case 3:
                yma ymaVar = (yma) viewGroup;
                ymaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                kk4 kk4Var3 = ((fk4) gf9Var).w;
                if (kk4Var3.p0.x()) {
                    ck4 ck4Var4 = kk4Var3.T;
                    int f14 = pa7Var.f1();
                    ck4Var4.a = pa7.B0(pa7Var.k);
                    ck4Var4.b = f14;
                    ymaVar.e(kk4Var3.p0.e(kk4Var3.T), z);
                } else {
                    ymaVar.e(false, z);
                }
                return true;
            default:
                gna gnaVar = (gna) viewGroup;
                gnaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                kk4 kk4Var4 = ((hk4) gf9Var).w;
                if (kk4Var4.p0.x()) {
                    ck4 ck4Var5 = kk4Var4.T;
                    int f15 = pa7Var.f1();
                    ck4Var5.a = pa7.B0(pa7Var.k);
                    ck4Var5.b = f15;
                    gnaVar.f(kk4Var4.p0.e(kk4Var4.T), z);
                } else {
                    gnaVar.f(false, z);
                }
                return true;
        }
    }
}
