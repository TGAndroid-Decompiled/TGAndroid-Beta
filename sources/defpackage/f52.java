package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class f52 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final ca7 b;
    public final boolean c;
    public final ViewGroup d;
    public final xe9 e;

    public f52(xe9 xe9Var, ViewGroup viewGroup, ca7 ca7Var, boolean z, byte b) {
        this.a = b;
        this.e = xe9Var;
        this.d = viewGroup;
        this.b = ca7Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        xe9 xe9Var = this.e;
        ViewGroup viewGroup = this.d;
        ca7 ca7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                wma wmaVar = (wma) viewGroup;
                wmaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                g52 g52Var = (g52) xe9Var;
                ck4 ck4Var = g52Var.I;
                h52 h52Var = g52Var.Y;
                if (h52Var.d.h2.M()) {
                    int f1 = ca7Var.f1();
                    ck4Var.a = ca7.B0(ca7Var.k);
                    ck4Var.b = f1;
                    wmaVar.b(h52Var.i0.containsKey(ck4Var), z);
                } else {
                    wmaVar.b(false, z);
                }
                return true;
            case 1:
                xh3 xh3Var = (xh3) viewGroup;
                xh3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                kk4 kk4Var = ((dk4) xe9Var).c;
                if (kk4Var.p0.U()) {
                    ck4 ck4Var2 = kk4Var.T;
                    int f12 = ca7Var.f1();
                    ck4Var2.a = ca7.B0(ca7Var.k);
                    ck4Var2.b = f12;
                    xh3Var.c0(kk4Var.p0.e(kk4Var.T), z);
                } else {
                    xh3Var.c0(false, z);
                }
                return true;
            case 2:
                wma wmaVar2 = (wma) viewGroup;
                wmaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                kk4 kk4Var2 = ((fk4) xe9Var).w;
                if (kk4Var2.p0.U()) {
                    ck4 ck4Var3 = kk4Var2.T;
                    int f13 = ca7Var.f1();
                    ck4Var3.a = ca7.B0(ca7Var.k);
                    ck4Var3.b = f13;
                    wmaVar2.b(kk4Var2.p0.e(kk4Var2.T), z);
                } else {
                    wmaVar2.b(false, z);
                }
                return true;
            case 3:
                rma rmaVar = (rma) viewGroup;
                rmaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                kk4 kk4Var3 = ((fk4) xe9Var).w;
                if (kk4Var3.p0.U()) {
                    ck4 ck4Var4 = kk4Var3.T;
                    int f14 = ca7Var.f1();
                    ck4Var4.a = ca7.B0(ca7Var.k);
                    ck4Var4.b = f14;
                    rmaVar.e(kk4Var3.p0.e(kk4Var3.T), z);
                } else {
                    rmaVar.e(false, z);
                }
                return true;
            default:
                zma zmaVar = (zma) viewGroup;
                zmaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                kk4 kk4Var4 = ((hk4) xe9Var).w;
                if (kk4Var4.p0.U()) {
                    ck4 ck4Var5 = kk4Var4.T;
                    int f15 = ca7Var.f1();
                    ck4Var5.a = ca7.B0(ca7Var.k);
                    ck4Var5.b = f15;
                    zmaVar.f(kk4Var4.p0.e(kk4Var4.T), z);
                } else {
                    zmaVar.f(false, z);
                }
                return true;
        }
    }
}
