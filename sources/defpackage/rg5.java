package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class rg5 extends sb9 {
    public final Context c;
    public final l0a d;
    public pg5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final sg5 x;

    public rg5(sg5 sg5Var, Context context) {
        this.x = sg5Var;
        this.c = context;
        l0a l0aVar = new l0a(true);
        this.d = l0aVar;
        l0aVar.a = new qg5(this);
    }

    @Override
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof sm6) {
            ((sm6) view).a();
        }
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        View view = yc9Var.a;
        if ((!(view instanceof sm6) || !this.x.V1.contains(Long.valueOf(((sm6) view).getUserId()))) && yc9Var.f == 0) {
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
        l0a l0aVar = this.d;
        int size = l0aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = l0aVar.e.size();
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
    public final void t(defpackage.yc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg5.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        sm6 sm6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    sm6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new kc9(-1, gl.M(56.0f)));
                    sm6Var = view;
                }
            } else {
                ?? n85Var = new n85(context, null);
                aub.h(ctb.ah, null, n85Var);
                n85Var.setTextColor(ctb.Hh);
                sm6Var = n85Var;
            }
        } else {
            sm6 sm6Var2 = new sm6(this.c, 2, 2, false, null);
            sm6Var2.setCustomRightImage(2131232200);
            sm6Var2.setNameColor(ctb.w0(null, ctb.eh, false));
            int w0 = ctb.w0(null, ctb.ch, false);
            int w02 = ctb.w0(null, ctb.gh, false);
            sm6Var2.P = true;
            sm6Var2.I = w0;
            sm6Var2.J = w02;
            sm6Var2.setDividerColor(ctb.kh);
            sm6Var = sm6Var2;
        }
        return new yc9(sm6Var);
    }
}
