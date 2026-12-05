package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class a52 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final e97 b;
    public final boolean c;
    public final ViewGroup d;
    public final sd9 e;

    public a52(sd9 sd9Var, ViewGroup viewGroup, e97 e97Var, boolean z, byte b) {
        this.a = b;
        this.e = sd9Var;
        this.d = viewGroup;
        this.b = e97Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        sd9 sd9Var = this.e;
        ViewGroup viewGroup = this.d;
        e97 e97Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                vla vlaVar = (vla) viewGroup;
                vlaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                b52 b52Var = (b52) sd9Var;
                wj4 wj4Var = b52Var.I;
                c52 c52Var = b52Var.Y;
                if (c52Var.d.h2.M()) {
                    int f1 = e97Var.f1();
                    wj4Var.a = e97.B0(e97Var.k);
                    wj4Var.b = f1;
                    vlaVar.b(c52Var.i0.containsKey(wj4Var), z);
                } else {
                    vlaVar.b(false, z);
                }
                return true;
            case 1:
                mh3 mh3Var = (mh3) viewGroup;
                mh3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ek4 ek4Var = ((xj4) sd9Var).c;
                if (ek4Var.p0.A0()) {
                    wj4 wj4Var2 = ek4Var.T;
                    int f12 = e97Var.f1();
                    wj4Var2.a = e97.B0(e97Var.k);
                    wj4Var2.b = f12;
                    mh3Var.d0(ek4Var.p0.f(ek4Var.T), z);
                } else {
                    mh3Var.d0(false, z);
                }
                return true;
            case 2:
                vla vlaVar2 = (vla) viewGroup;
                vlaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                ek4 ek4Var2 = ((zj4) sd9Var).w;
                if (ek4Var2.p0.A0()) {
                    wj4 wj4Var3 = ek4Var2.T;
                    int f13 = e97Var.f1();
                    wj4Var3.a = e97.B0(e97Var.k);
                    wj4Var3.b = f13;
                    vlaVar2.b(ek4Var2.p0.f(ek4Var2.T), z);
                } else {
                    vlaVar2.b(false, z);
                }
                return true;
            case 3:
                qla qlaVar = (qla) viewGroup;
                qlaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                ek4 ek4Var3 = ((zj4) sd9Var).w;
                if (ek4Var3.p0.A0()) {
                    wj4 wj4Var4 = ek4Var3.T;
                    int f14 = e97Var.f1();
                    wj4Var4.a = e97.B0(e97Var.k);
                    wj4Var4.b = f14;
                    qlaVar.e(ek4Var3.p0.f(ek4Var3.T), z);
                } else {
                    qlaVar.e(false, z);
                }
                return true;
            default:
                yla ylaVar = (yla) viewGroup;
                ylaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                ek4 ek4Var4 = ((bk4) sd9Var).w;
                if (ek4Var4.p0.A0()) {
                    wj4 wj4Var5 = ek4Var4.T;
                    int f15 = e97Var.f1();
                    wj4Var5.a = e97.B0(e97Var.k);
                    wj4Var5.b = f15;
                    ylaVar.f(ek4Var4.p0.f(ek4Var4.T), z);
                } else {
                    ylaVar.f(false, z);
                }
                return true;
        }
    }
}
