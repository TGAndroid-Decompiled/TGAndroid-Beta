package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class ak5 extends cg9 {
    public final Context c;
    public final p4a d;
    public yj5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final bk5 x;

    public ak5(bk5 bk5Var, Context context) {
        this.x = bk5Var;
        this.c = context;
        p4a p4aVar = new p4a(true);
        this.d = p4aVar;
        p4aVar.a = new zj5(this);
    }

    @Override
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof eq6) {
            ((eq6) view).a();
        }
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        View view = eh9Var.a;
        if ((!(view instanceof eq6) || !this.x.V1.contains(Long.valueOf(((eq6) view).getUserId()))) && eh9Var.f == 0) {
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
        p4a p4aVar = this.d;
        int size = p4aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = p4aVar.e.size();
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
    public final void t(defpackage.eh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak5.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        eq6 eq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    eq6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new qg9(-1, bm.M(56.0f)));
                    eq6Var = view;
                }
            } else {
                ?? ub5Var = new ub5(context, null);
                ezb.h(cyb.Sg, null, ub5Var);
                ub5Var.setTextColor(cyb.zh);
                eq6Var = ub5Var;
            }
        } else {
            eq6 eq6Var2 = new eq6(this.c, 2, 2, false, null);
            eq6Var2.setCustomRightImage(2131232202);
            eq6Var2.setNameColor(cyb.v0(null, cyb.Wg, false));
            int v0 = cyb.v0(null, cyb.Ug, false);
            int v02 = cyb.v0(null, cyb.Yg, false);
            eq6Var2.P = true;
            eq6Var2.I = v0;
            eq6Var2.J = v02;
            eq6Var2.setDividerColor(cyb.ch);
            eq6Var = eq6Var2;
        }
        return new eh9(eq6Var);
    }
}
