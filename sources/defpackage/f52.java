package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class f52 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final bb7 b;
    public final boolean c;
    public final ViewGroup d;
    public final dg9 e;

    public f52(dg9 dg9Var, ViewGroup viewGroup, bb7 bb7Var, boolean z, byte b) {
        this.a = b;
        this.e = dg9Var;
        this.d = viewGroup;
        this.b = bb7Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        dg9 dg9Var = this.e;
        ViewGroup viewGroup = this.d;
        bb7 bb7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                joa joaVar = (joa) viewGroup;
                joaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                g52 g52Var = (g52) dg9Var;
                rk4 rk4Var = g52Var.I;
                h52 h52Var = g52Var.Y;
                if (h52Var.d.h2.M()) {
                    int f1 = bb7Var.f1();
                    rk4Var.a = bb7.B0(bb7Var.k);
                    rk4Var.b = f1;
                    joaVar.b(h52Var.i0.containsKey(rk4Var), z);
                } else {
                    joaVar.b(false, z);
                }
                return true;
            case 1:
                ki3 ki3Var = (ki3) viewGroup;
                ki3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                zk4 zk4Var = ((sk4) dg9Var).c;
                if (zk4Var.p0.u()) {
                    rk4 rk4Var2 = zk4Var.T;
                    int f12 = bb7Var.f1();
                    rk4Var2.a = bb7.B0(bb7Var.k);
                    rk4Var2.b = f12;
                    ki3Var.c0(zk4Var.p0.b(zk4Var.T), z);
                } else {
                    ki3Var.c0(false, z);
                }
                return true;
            case 2:
                joa joaVar2 = (joa) viewGroup;
                joaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                zk4 zk4Var2 = ((uk4) dg9Var).w;
                if (zk4Var2.p0.u()) {
                    rk4 rk4Var3 = zk4Var2.T;
                    int f13 = bb7Var.f1();
                    rk4Var3.a = bb7.B0(bb7Var.k);
                    rk4Var3.b = f13;
                    joaVar2.b(zk4Var2.p0.b(zk4Var2.T), z);
                } else {
                    joaVar2.b(false, z);
                }
                return true;
            case 3:
                foa foaVar = (foa) viewGroup;
                foaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                zk4 zk4Var3 = ((uk4) dg9Var).w;
                if (zk4Var3.p0.u()) {
                    rk4 rk4Var4 = zk4Var3.T;
                    int f14 = bb7Var.f1();
                    rk4Var4.a = bb7.B0(bb7Var.k);
                    rk4Var4.b = f14;
                    foaVar.e(zk4Var3.p0.b(zk4Var3.T), z);
                } else {
                    foaVar.e(false, z);
                }
                return true;
            default:
                moa moaVar = (moa) viewGroup;
                moaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                zk4 zk4Var4 = ((wk4) dg9Var).w;
                if (zk4Var4.p0.u()) {
                    rk4 rk4Var5 = zk4Var4.T;
                    int f15 = bb7Var.f1();
                    rk4Var5.a = bb7.B0(bb7Var.k);
                    rk4Var5.b = f15;
                    moaVar.f(zk4Var4.p0.b(zk4Var4.T), z);
                } else {
                    moaVar.f(false, z);
                }
                return true;
        }
    }
}
