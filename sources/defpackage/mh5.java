package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class mh5 extends lc9 {
    public final Context c;
    public final c1a d;
    public kh5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final nh5 x;

    public mh5(nh5 nh5Var, Context context) {
        this.x = nh5Var;
        this.c = context;
        c1a c1aVar = new c1a(true);
        this.d = c1aVar;
        c1aVar.a = new lh5(this);
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        View view = pd9Var.a;
        if ((!(view instanceof mn6) || !this.x.V1.contains(Long.valueOf(((mn6) view).getUserId()))) && pd9Var.f == 0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh5.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        mn6 mn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    mn6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new bd9(-1, pl.M(56.0f)));
                    mn6Var = view;
                }
            } else {
                ?? i95Var = new i95(context, null);
                uub.h(wtb.ah, null, i95Var);
                i95Var.setTextColor(wtb.Hh);
                mn6Var = i95Var;
            }
        } else {
            mn6 mn6Var2 = new mn6(this.c, 2, 2, false, null);
            mn6Var2.setCustomRightImage(2131232200);
            mn6Var2.setNameColor(wtb.w0(null, wtb.eh, false));
            int w0 = wtb.w0(null, wtb.ch, false);
            int w02 = wtb.w0(null, wtb.gh, false);
            mn6Var2.P = true;
            mn6Var2.I = w0;
            mn6Var2.J = w02;
            mn6Var2.setDividerColor(wtb.kh);
            mn6Var = mn6Var2;
        }
        return new pd9(mn6Var);
    }
}
