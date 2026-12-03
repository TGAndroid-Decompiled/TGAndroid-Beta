package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class b52 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final u87 b;
    public final boolean c;
    public final ViewGroup d;
    public final lc9 e;

    public b52(lc9 lc9Var, ViewGroup viewGroup, u87 u87Var, boolean z, byte b) {
        this.a = b;
        this.e = lc9Var;
        this.d = viewGroup;
        this.b = u87Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        lc9 lc9Var = this.e;
        ViewGroup viewGroup = this.d;
        u87 u87Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                oka okaVar = (oka) viewGroup;
                okaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                c52 c52Var = (c52) lc9Var;
                mj4 mj4Var = c52Var.I;
                d52 d52Var = c52Var.Y;
                if (d52Var.d.h2.M()) {
                    int f1 = u87Var.f1();
                    mj4Var.a = u87.B0(u87Var.k);
                    mj4Var.b = f1;
                    okaVar.b(d52Var.i0.containsKey(mj4Var), z);
                } else {
                    okaVar.b(false, z);
                }
                return true;
            case 1:
                nh3 nh3Var = (nh3) viewGroup;
                nh3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                uj4 uj4Var = ((nj4) lc9Var).c;
                if (uj4Var.p0.x0()) {
                    mj4 mj4Var2 = uj4Var.T;
                    int f12 = u87Var.f1();
                    mj4Var2.a = u87.B0(u87Var.k);
                    mj4Var2.b = f12;
                    nh3Var.e0(uj4Var.p0.f(uj4Var.T), z);
                } else {
                    nh3Var.e0(false, z);
                }
                return true;
            case 2:
                oka okaVar2 = (oka) viewGroup;
                okaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                uj4 uj4Var2 = ((pj4) lc9Var).w;
                if (uj4Var2.p0.x0()) {
                    mj4 mj4Var3 = uj4Var2.T;
                    int f13 = u87Var.f1();
                    mj4Var3.a = u87.B0(u87Var.k);
                    mj4Var3.b = f13;
                    okaVar2.b(uj4Var2.p0.f(uj4Var2.T), z);
                } else {
                    okaVar2.b(false, z);
                }
                return true;
            case 3:
                kka kkaVar = (kka) viewGroup;
                kkaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                uj4 uj4Var3 = ((pj4) lc9Var).w;
                if (uj4Var3.p0.x0()) {
                    mj4 mj4Var4 = uj4Var3.T;
                    int f14 = u87Var.f1();
                    mj4Var4.a = u87.B0(u87Var.k);
                    mj4Var4.b = f14;
                    kkaVar.e(uj4Var3.p0.f(uj4Var3.T), z);
                } else {
                    kkaVar.e(false, z);
                }
                return true;
            default:
                rka rkaVar = (rka) viewGroup;
                rkaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                uj4 uj4Var4 = ((rj4) lc9Var).w;
                if (uj4Var4.p0.x0()) {
                    mj4 mj4Var5 = uj4Var4.T;
                    int f15 = u87Var.f1();
                    mj4Var5.a = u87.B0(u87Var.k);
                    mj4Var5.b = f15;
                    rkaVar.f(uj4Var4.p0.f(uj4Var4.T), z);
                } else {
                    rkaVar.f(false, z);
                }
                return true;
        }
    }
}
