package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class a52 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final dc7 b;
    public final boolean c;
    public final ViewGroup d;
    public final bh9 e;

    public a52(bh9 bh9Var, ViewGroup viewGroup, dc7 dc7Var, boolean z, byte b) {
        this.a = b;
        this.e = bh9Var;
        this.d = viewGroup;
        this.b = dc7Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        bh9 bh9Var = this.e;
        ViewGroup viewGroup = this.d;
        dc7 dc7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                cpa cpaVar = (cpa) viewGroup;
                cpaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                b52 b52Var = (b52) bh9Var;
                ol4 ol4Var = b52Var.L;
                c52 c52Var = b52Var.b0;
                if (c52Var.d.k2.N()) {
                    int j1 = dc7Var.j1();
                    ol4Var.a = dc7.E0(dc7Var.k);
                    ol4Var.b = j1;
                    cpaVar.b(c52Var.l0.containsKey(ol4Var), z);
                } else {
                    cpaVar.b(false, z);
                }
                return true;
            case 1:
                yi3 yi3Var = (yi3) viewGroup;
                yi3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                vl4 vl4Var = ((pl4) bh9Var).c;
                if (vl4Var.s0.q()) {
                    ol4 ol4Var2 = vl4Var.W;
                    int j12 = dc7Var.j1();
                    ol4Var2.a = dc7.E0(dc7Var.k);
                    ol4Var2.b = j12;
                    yi3Var.c0(vl4Var.s0.b(vl4Var.W), z);
                } else {
                    yi3Var.c0(false, z);
                }
                return true;
            case 2:
                cpa cpaVar2 = (cpa) viewGroup;
                cpaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                vl4 vl4Var2 = ((rl4) bh9Var).w;
                if (vl4Var2.s0.q()) {
                    ol4 ol4Var3 = vl4Var2.W;
                    int j13 = dc7Var.j1();
                    ol4Var3.a = dc7.E0(dc7Var.k);
                    ol4Var3.b = j13;
                    cpaVar2.b(vl4Var2.s0.b(vl4Var2.W), z);
                } else {
                    cpaVar2.b(false, z);
                }
                return true;
            case 3:
                yoa yoaVar = (yoa) viewGroup;
                yoaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vl4 vl4Var3 = ((rl4) bh9Var).w;
                if (vl4Var3.s0.q()) {
                    ol4 ol4Var4 = vl4Var3.W;
                    int j14 = dc7Var.j1();
                    ol4Var4.a = dc7.E0(dc7Var.k);
                    ol4Var4.b = j14;
                    yoaVar.e(vl4Var3.s0.b(vl4Var3.W), z);
                } else {
                    yoaVar.e(false, z);
                }
                return true;
            default:
                fpa fpaVar = (fpa) viewGroup;
                fpaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vl4 vl4Var4 = ((sl4) bh9Var).w;
                if (vl4Var4.s0.q()) {
                    ol4 ol4Var5 = vl4Var4.W;
                    int j15 = dc7Var.j1();
                    ol4Var5.a = dc7.E0(dc7Var.k);
                    ol4Var5.b = j15;
                    fpaVar.f(vl4Var4.s0.b(vl4Var4.W), z);
                } else {
                    fpaVar.f(false, z);
                }
                return true;
        }
    }
}
