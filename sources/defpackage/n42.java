package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class n42 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final a87 b;
    public final boolean c;
    public final ViewGroup d;
    public final sb9 e;

    public n42(sb9 sb9Var, ViewGroup viewGroup, a87 a87Var, boolean z, byte b) {
        this.a = b;
        this.e = sb9Var;
        this.d = viewGroup;
        this.b = a87Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        sb9 sb9Var = this.e;
        ViewGroup viewGroup = this.d;
        a87 a87Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                xja xjaVar = (xja) viewGroup;
                xjaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                o42 o42Var = (o42) sb9Var;
                si4 si4Var = o42Var.I;
                p42 p42Var = o42Var.Y;
                if (p42Var.d.h2.N()) {
                    int e1 = a87Var.e1();
                    si4Var.a = a87.B0(a87Var.k);
                    si4Var.b = e1;
                    xjaVar.b(p42Var.i0.containsKey(si4Var), z);
                } else {
                    xjaVar.b(false, z);
                }
                return true;
            case 1:
                tg3 tg3Var = (tg3) viewGroup;
                tg3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                aj4 aj4Var = ((ti4) sb9Var).c;
                if (aj4Var.p0.j0()) {
                    si4 si4Var2 = aj4Var.T;
                    int e12 = a87Var.e1();
                    si4Var2.a = a87.B0(a87Var.k);
                    si4Var2.b = e12;
                    tg3Var.d0(aj4Var.p0.f(aj4Var.T), z);
                } else {
                    tg3Var.d0(false, z);
                }
                return true;
            case 2:
                xja xjaVar2 = (xja) viewGroup;
                xjaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                aj4 aj4Var2 = ((vi4) sb9Var).w;
                if (aj4Var2.p0.j0()) {
                    si4 si4Var3 = aj4Var2.T;
                    int e13 = a87Var.e1();
                    si4Var3.a = a87.B0(a87Var.k);
                    si4Var3.b = e13;
                    xjaVar2.b(aj4Var2.p0.f(aj4Var2.T), z);
                } else {
                    xjaVar2.b(false, z);
                }
                return true;
            case 3:
                tja tjaVar = (tja) viewGroup;
                tjaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                aj4 aj4Var3 = ((vi4) sb9Var).w;
                if (aj4Var3.p0.j0()) {
                    si4 si4Var4 = aj4Var3.T;
                    int e14 = a87Var.e1();
                    si4Var4.a = a87.B0(a87Var.k);
                    si4Var4.b = e14;
                    tjaVar.e(aj4Var3.p0.f(aj4Var3.T), z);
                } else {
                    tjaVar.e(false, z);
                }
                return true;
            default:
                aka akaVar = (aka) viewGroup;
                akaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                aj4 aj4Var4 = ((xi4) sb9Var).w;
                if (aj4Var4.p0.j0()) {
                    si4 si4Var5 = aj4Var4.T;
                    int e15 = a87Var.e1();
                    si4Var5.a = a87.B0(a87Var.k);
                    si4Var5.b = e15;
                    akaVar.f(aj4Var4.p0.f(aj4Var4.T), z);
                } else {
                    akaVar.f(false, z);
                }
                return true;
        }
    }
}
