package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class lh5 extends lc9 {
    public final Context c;
    public final c1a d;
    public jh5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final mh5 x;

    public lh5(mh5 mh5Var, Context context) {
        this.x = mh5Var;
        this.c = context;
        c1a c1aVar = new c1a(true);
        this.d = c1aVar;
        c1aVar.a = new kh5(this);
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ln6) {
            ((ln6) view).a();
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        View view = pd9Var.a;
        if ((!(view instanceof ln6) || !this.x.V1.contains(Long.valueOf(((ln6) view).getUserId()))) && pd9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.f;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        if (i != this.w && i != this.s) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void f() {
        this.f = 1;
        c1a c1aVar = this.d;
        int size = c1aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = c1aVar.e.size();
        if (size2 != 0) {
            int i2 = this.f;
            this.w = i2;
            this.f = size2 + 1 + i2;
        } else {
            this.w = -1;
        }
        int i3 = this.f;
        this.f = i3 + 1;
        this.r = i3;
        super.f();
    }

    @Override
    public final void t(defpackage.pd9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh5.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ln6 ln6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    ln6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new bd9(-1, ol.M(56.0f)));
                    ln6Var = view;
                }
            } else {
                ?? h95Var = new h95(context, null);
                vub.h(xtb.ah, null, h95Var);
                h95Var.setTextColor(xtb.Hh);
                ln6Var = h95Var;
            }
        } else {
            ln6 ln6Var2 = new ln6(this.c, 2, 2, false, null);
            ln6Var2.setCustomRightImage(2131232200);
            ln6Var2.setNameColor(xtb.w0(null, xtb.eh, false));
            int w0 = xtb.w0(null, xtb.ch, false);
            int w02 = xtb.w0(null, xtb.gh, false);
            ln6Var2.P = true;
            ln6Var2.I = w0;
            ln6Var2.J = w02;
            ln6Var2.setDividerColor(xtb.kh);
            ln6Var = ln6Var2;
        }
        return new pd9(ln6Var);
    }
}
