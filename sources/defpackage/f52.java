package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class f52 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final xa7 b;
    public final boolean c;
    public final ViewGroup d;
    public final zf9 e;

    public f52(zf9 zf9Var, ViewGroup viewGroup, xa7 xa7Var, boolean z, byte b) {
        this.a = b;
        this.e = zf9Var;
        this.d = viewGroup;
        this.b = xa7Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        zf9 zf9Var = this.e;
        ViewGroup viewGroup = this.d;
        xa7 xa7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                foa foaVar = (foa) viewGroup;
                foaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                g52 g52Var = (g52) zf9Var;
                ok4 ok4Var = g52Var.I;
                h52 h52Var = g52Var.Y;
                if (h52Var.d.h2.M()) {
                    int f1 = xa7Var.f1();
                    ok4Var.a = xa7.B0(xa7Var.k);
                    ok4Var.b = f1;
                    foaVar.b(h52Var.i0.containsKey(ok4Var), z);
                } else {
                    foaVar.b(false, z);
                }
                return true;
            case 1:
                ji3 ji3Var = (ji3) viewGroup;
                ji3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                wk4 wk4Var = ((pk4) zf9Var).c;
                if (wk4Var.p0.u()) {
                    ok4 ok4Var2 = wk4Var.T;
                    int f12 = xa7Var.f1();
                    ok4Var2.a = xa7.B0(xa7Var.k);
                    ok4Var2.b = f12;
                    ji3Var.c0(wk4Var.p0.b(wk4Var.T), z);
                } else {
                    ji3Var.c0(false, z);
                }
                return true;
            case 2:
                foa foaVar2 = (foa) viewGroup;
                foaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                wk4 wk4Var2 = ((rk4) zf9Var).w;
                if (wk4Var2.p0.u()) {
                    ok4 ok4Var3 = wk4Var2.T;
                    int f13 = xa7Var.f1();
                    ok4Var3.a = xa7.B0(xa7Var.k);
                    ok4Var3.b = f13;
                    foaVar2.b(wk4Var2.p0.b(wk4Var2.T), z);
                } else {
                    foaVar2.b(false, z);
                }
                return true;
            case 3:
                boa boaVar = (boa) viewGroup;
                boaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                wk4 wk4Var3 = ((rk4) zf9Var).w;
                if (wk4Var3.p0.u()) {
                    ok4 ok4Var4 = wk4Var3.T;
                    int f14 = xa7Var.f1();
                    ok4Var4.a = xa7.B0(xa7Var.k);
                    ok4Var4.b = f14;
                    boaVar.e(wk4Var3.p0.b(wk4Var3.T), z);
                } else {
                    boaVar.e(false, z);
                }
                return true;
            default:
                ioa ioaVar = (ioa) viewGroup;
                ioaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                wk4 wk4Var4 = ((tk4) zf9Var).w;
                if (wk4Var4.p0.u()) {
                    ok4 ok4Var5 = wk4Var4.T;
                    int f15 = xa7Var.f1();
                    ok4Var5.a = xa7.B0(xa7Var.k);
                    ok4Var5.b = f15;
                    ioaVar.f(wk4Var4.p0.b(wk4Var4.T), z);
                } else {
                    ioaVar.f(false, z);
                }
                return true;
        }
    }
}
