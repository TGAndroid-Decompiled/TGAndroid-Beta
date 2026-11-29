package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class t42 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final s67 b;
    public final boolean c;
    public final ViewGroup d;
    public final t99 e;

    public t42(t99 t99Var, ViewGroup viewGroup, s67 s67Var, boolean z, byte b) {
        this.a = b;
        this.e = t99Var;
        this.d = viewGroup;
        this.b = s67Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        t99 t99Var = this.e;
        ViewGroup viewGroup = this.d;
        s67 s67Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                tha thaVar = (tha) viewGroup;
                thaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                u42 u42Var = (u42) t99Var;
                wh4 wh4Var = u42Var.I;
                v42 v42Var = u42Var.Y;
                if (v42Var.b.U2.z()) {
                    int e1 = s67Var.e1();
                    wh4Var.a = s67.B0(s67Var.k);
                    wh4Var.b = e1;
                    thaVar.b(v42Var.U.containsKey(wh4Var), z);
                } else {
                    thaVar.b(false, z);
                }
                return true;
            case 1:
                xg3 xg3Var = (xg3) viewGroup;
                xg3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                fi4 fi4Var = ((xh4) t99Var).c;
                if (fi4Var.p0.u()) {
                    wh4 wh4Var2 = fi4Var.T;
                    int e12 = s67Var.e1();
                    wh4Var2.a = s67.B0(s67Var.k);
                    wh4Var2.b = e12;
                    xg3Var.e0(fi4Var.p0.d(fi4Var.T), z);
                } else {
                    xg3Var.e0(false, z);
                }
                return true;
            case 2:
                tha thaVar2 = (tha) viewGroup;
                thaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                fi4 fi4Var2 = ((zh4) t99Var).w;
                if (fi4Var2.p0.u()) {
                    wh4 wh4Var3 = fi4Var2.T;
                    int e13 = s67Var.e1();
                    wh4Var3.a = s67.B0(s67Var.k);
                    wh4Var3.b = e13;
                    thaVar2.b(fi4Var2.p0.d(fi4Var2.T), z);
                } else {
                    thaVar2.b(false, z);
                }
                return true;
            case 3:
                pha phaVar = (pha) viewGroup;
                phaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                fi4 fi4Var3 = ((zh4) t99Var).w;
                if (fi4Var3.p0.u()) {
                    wh4 wh4Var4 = fi4Var3.T;
                    int e14 = s67Var.e1();
                    wh4Var4.a = s67.B0(s67Var.k);
                    wh4Var4.b = e14;
                    phaVar.e(fi4Var3.p0.d(fi4Var3.T), z);
                } else {
                    phaVar.e(false, z);
                }
                return true;
            default:
                wha whaVar = (wha) viewGroup;
                whaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                fi4 fi4Var4 = ((bi4) t99Var).w;
                if (fi4Var4.p0.u()) {
                    wh4 wh4Var5 = fi4Var4.T;
                    int e15 = s67Var.e1();
                    wh4Var5.a = s67.B0(s67Var.k);
                    wh4Var5.b = e15;
                    whaVar.f(fi4Var4.p0.d(fi4Var4.T), z);
                } else {
                    whaVar.f(false, z);
                }
                return true;
        }
    }
}
