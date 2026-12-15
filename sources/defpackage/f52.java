package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class f52 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final db7 b;
    public final boolean c;
    public final ViewGroup d;
    public final fg9 e;

    public f52(fg9 fg9Var, ViewGroup viewGroup, db7 db7Var, boolean z, byte b) {
        this.a = b;
        this.e = fg9Var;
        this.d = viewGroup;
        this.b = db7Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        fg9 fg9Var = this.e;
        ViewGroup viewGroup = this.d;
        db7 db7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                loa loaVar = (loa) viewGroup;
                loaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                g52 g52Var = (g52) fg9Var;
                rk4 rk4Var = g52Var.I;
                h52 h52Var = g52Var.Y;
                if (h52Var.d.h2.M()) {
                    int f1 = db7Var.f1();
                    rk4Var.a = db7.B0(db7Var.k);
                    rk4Var.b = f1;
                    loaVar.b(h52Var.i0.containsKey(rk4Var), z);
                } else {
                    loaVar.b(false, z);
                }
                return true;
            case 1:
                ki3 ki3Var = (ki3) viewGroup;
                ki3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                zk4 zk4Var = ((sk4) fg9Var).c;
                if (zk4Var.p0.u()) {
                    rk4 rk4Var2 = zk4Var.T;
                    int f12 = db7Var.f1();
                    rk4Var2.a = db7.B0(db7Var.k);
                    rk4Var2.b = f12;
                    ki3Var.c0(zk4Var.p0.b(zk4Var.T), z);
                } else {
                    ki3Var.c0(false, z);
                }
                return true;
            case 2:
                loa loaVar2 = (loa) viewGroup;
                loaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                zk4 zk4Var2 = ((uk4) fg9Var).w;
                if (zk4Var2.p0.u()) {
                    rk4 rk4Var3 = zk4Var2.T;
                    int f13 = db7Var.f1();
                    rk4Var3.a = db7.B0(db7Var.k);
                    rk4Var3.b = f13;
                    loaVar2.b(zk4Var2.p0.b(zk4Var2.T), z);
                } else {
                    loaVar2.b(false, z);
                }
                return true;
            case 3:
                hoa hoaVar = (hoa) viewGroup;
                hoaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                zk4 zk4Var3 = ((uk4) fg9Var).w;
                if (zk4Var3.p0.u()) {
                    rk4 rk4Var4 = zk4Var3.T;
                    int f14 = db7Var.f1();
                    rk4Var4.a = db7.B0(db7Var.k);
                    rk4Var4.b = f14;
                    hoaVar.e(zk4Var3.p0.b(zk4Var3.T), z);
                } else {
                    hoaVar.e(false, z);
                }
                return true;
            default:
                ooa ooaVar = (ooa) viewGroup;
                ooaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                zk4 zk4Var4 = ((wk4) fg9Var).w;
                if (zk4Var4.p0.u()) {
                    rk4 rk4Var5 = zk4Var4.T;
                    int f15 = db7Var.f1();
                    rk4Var5.a = db7.B0(db7Var.k);
                    rk4Var5.b = f15;
                    ooaVar.f(zk4Var4.p0.b(zk4Var4.T), z);
                } else {
                    ooaVar.f(false, z);
                }
                return true;
        }
    }
}
