package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class f52 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final ab7 b;
    public final boolean c;
    public final ViewGroup d;
    public final cg9 e;

    public f52(cg9 cg9Var, ViewGroup viewGroup, ab7 ab7Var, boolean z, byte b) {
        this.a = b;
        this.e = cg9Var;
        this.d = viewGroup;
        this.b = ab7Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        cg9 cg9Var = this.e;
        ViewGroup viewGroup = this.d;
        ab7 ab7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                ioa ioaVar = (ioa) viewGroup;
                ioaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                g52 g52Var = (g52) cg9Var;
                qk4 qk4Var = g52Var.I;
                h52 h52Var = g52Var.Y;
                if (h52Var.d.h2.M()) {
                    int f1 = ab7Var.f1();
                    qk4Var.a = ab7.B0(ab7Var.k);
                    qk4Var.b = f1;
                    ioaVar.b(h52Var.i0.containsKey(qk4Var), z);
                } else {
                    ioaVar.b(false, z);
                }
                return true;
            case 1:
                ki3 ki3Var = (ki3) viewGroup;
                ki3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                yk4 yk4Var = ((rk4) cg9Var).c;
                if (yk4Var.p0.u()) {
                    qk4 qk4Var2 = yk4Var.T;
                    int f12 = ab7Var.f1();
                    qk4Var2.a = ab7.B0(ab7Var.k);
                    qk4Var2.b = f12;
                    ki3Var.c0(yk4Var.p0.b(yk4Var.T), z);
                } else {
                    ki3Var.c0(false, z);
                }
                return true;
            case 2:
                ioa ioaVar2 = (ioa) viewGroup;
                ioaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                yk4 yk4Var2 = ((tk4) cg9Var).w;
                if (yk4Var2.p0.u()) {
                    qk4 qk4Var3 = yk4Var2.T;
                    int f13 = ab7Var.f1();
                    qk4Var3.a = ab7.B0(ab7Var.k);
                    qk4Var3.b = f13;
                    ioaVar2.b(yk4Var2.p0.b(yk4Var2.T), z);
                } else {
                    ioaVar2.b(false, z);
                }
                return true;
            case 3:
                eoa eoaVar = (eoa) viewGroup;
                eoaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                yk4 yk4Var3 = ((tk4) cg9Var).w;
                if (yk4Var3.p0.u()) {
                    qk4 qk4Var4 = yk4Var3.T;
                    int f14 = ab7Var.f1();
                    qk4Var4.a = ab7.B0(ab7Var.k);
                    qk4Var4.b = f14;
                    eoaVar.e(yk4Var3.p0.b(yk4Var3.T), z);
                } else {
                    eoaVar.e(false, z);
                }
                return true;
            default:
                loa loaVar = (loa) viewGroup;
                loaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                yk4 yk4Var4 = ((vk4) cg9Var).w;
                if (yk4Var4.p0.u()) {
                    qk4 qk4Var5 = yk4Var4.T;
                    int f15 = ab7Var.f1();
                    qk4Var5.a = ab7.B0(ab7Var.k);
                    qk4Var5.b = f15;
                    loaVar.f(yk4Var4.p0.b(yk4Var4.T), z);
                } else {
                    loaVar.f(false, z);
                }
                return true;
        }
    }
}
