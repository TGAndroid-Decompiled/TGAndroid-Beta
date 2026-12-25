package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class c72 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final qh7 b;
    public final boolean c;
    public final ViewGroup d;
    public final tn9 e;

    public c72(tn9 tn9Var, ViewGroup viewGroup, qh7 qh7Var, boolean z, byte b) {
        this.a = b;
        this.e = tn9Var;
        this.d = viewGroup;
        this.b = qh7Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        tn9 tn9Var = this.e;
        ViewGroup viewGroup = this.d;
        qh7 qh7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                zwa zwaVar = (zwa) viewGroup;
                zwaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                d72 d72Var = (d72) tn9Var;
                mp4 mp4Var = d72Var.L;
                e72 e72Var = d72Var.b0;
                if (e72Var.d.k2.N()) {
                    int i1 = qh7Var.i1();
                    mp4Var.a = qh7.E0(qh7Var.k);
                    mp4Var.b = i1;
                    zwaVar.b(e72Var.l0.containsKey(mp4Var), z);
                } else {
                    zwaVar.b(false, z);
                }
                return true;
            case 1:
                am3 am3Var = (am3) viewGroup;
                am3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                vp4 vp4Var = ((np4) tn9Var).c;
                if (vp4Var.s0.r()) {
                    mp4 mp4Var2 = vp4Var.W;
                    int i12 = qh7Var.i1();
                    mp4Var2.a = qh7.E0(qh7Var.k);
                    mp4Var2.b = i12;
                    am3Var.a0(vp4Var.s0.b(vp4Var.W), z);
                } else {
                    am3Var.a0(false, z);
                }
                return true;
            case 2:
                zwa zwaVar2 = (zwa) viewGroup;
                zwaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                vp4 vp4Var2 = ((pp4) tn9Var).w;
                if (vp4Var2.s0.r()) {
                    mp4 mp4Var3 = vp4Var2.W;
                    int i13 = qh7Var.i1();
                    mp4Var3.a = qh7.E0(qh7Var.k);
                    mp4Var3.b = i13;
                    zwaVar2.b(vp4Var2.s0.b(vp4Var2.W), z);
                } else {
                    zwaVar2.b(false, z);
                }
                return true;
            case 3:
                vwa vwaVar = (vwa) viewGroup;
                vwaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vp4 vp4Var3 = ((pp4) tn9Var).w;
                if (vp4Var3.s0.r()) {
                    mp4 mp4Var4 = vp4Var3.W;
                    int i14 = qh7Var.i1();
                    mp4Var4.a = qh7.E0(qh7Var.k);
                    mp4Var4.b = i14;
                    vwaVar.e(vp4Var3.s0.b(vp4Var3.W), z);
                } else {
                    vwaVar.e(false, z);
                }
                return true;
            default:
                cxa cxaVar = (cxa) viewGroup;
                cxaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vp4 vp4Var4 = ((rp4) tn9Var).w;
                if (vp4Var4.s0.r()) {
                    mp4 mp4Var5 = vp4Var4.W;
                    int i15 = qh7Var.i1();
                    mp4Var5.a = qh7.E0(qh7Var.k);
                    mp4Var5.b = i15;
                    cxaVar.f(vp4Var4.s0.b(vp4Var4.W), z);
                } else {
                    cxaVar.f(false, z);
                }
                return true;
        }
    }
}
