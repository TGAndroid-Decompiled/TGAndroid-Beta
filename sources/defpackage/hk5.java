package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class hk5 extends bh9 {
    public final Context c;
    public final q5a d;
    public gk5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final ik5 x;

    public hk5(ik5 ik5Var, Context context) {
        this.x = ik5Var;
        this.c = context;
        q5a q5aVar = new q5a(true);
        this.d = q5aVar;
        q5aVar.a = new nk4(this);
    }

    @Override
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof fr6) {
            ((fr6) view).a();
        }
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        View view = ci9Var.a;
        if ((!(view instanceof fr6) || !this.x.Y1.contains(Long.valueOf(((fr6) view).getUserId()))) && ci9Var.f == 0) {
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
        q5a q5aVar = this.d;
        int size = q5aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = q5aVar.e.size();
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
    public final void t(defpackage.ci9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk5.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        fr6 fr6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    fr6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new oh9(-1, nm.M(56.0f)));
                    fr6Var = view;
                }
            } else {
                ?? kd5Var = new kd5(context, null);
                ane.h(yle.Sg, null, kd5Var);
                kd5Var.setTextColor(yle.zh);
                fr6Var = kd5Var;
            }
        } else {
            fr6 fr6Var2 = new fr6(2, 2, null, this.c, false);
            fr6Var2.setCustomRightImage(2131232207);
            fr6Var2.setNameColor(yle.v0(null, yle.Wg, false));
            int v0 = yle.v0(null, yle.Ug, false);
            int v02 = yle.v0(null, yle.Yg, false);
            fr6Var2.S = true;
            fr6Var2.L = v0;
            fr6Var2.M = v02;
            fr6Var2.setDividerColor(yle.ch);
            fr6Var = fr6Var2;
        }
        return new ci9(fr6Var);
    }
}
