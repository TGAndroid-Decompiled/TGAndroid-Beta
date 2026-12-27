package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class tp5 extends no9 {
    public final Context c;
    public final oda d;
    public rp5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final up5 x;

    public tp5(up5 up5Var, Context context) {
        this.x = up5Var;
        this.c = context;
        oda odaVar = new oda(true);
        this.d = odaVar;
        odaVar.a = new sp5(this);
    }

    @Override
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        View view = pp9Var.a;
        if ((!(view instanceof sw6) || !this.x.Y1.contains(Long.valueOf(((sw6) view).getUserId()))) && pp9Var.f == 0) {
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
        oda odaVar = this.d;
        int size = odaVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = odaVar.e.size();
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
    public final void t(defpackage.pp9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp5.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        sw6 sw6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    sw6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new bp9(-1, an.M(56.0f)));
                    sw6Var = view;
                }
            } else {
                ?? mh5Var = new mh5(context, null);
                qsd.h(ord.Sg, null, mh5Var);
                mh5Var.setTextColor(ord.zh);
                sw6Var = mh5Var;
            }
        } else {
            sw6 sw6Var2 = new sw6(2, 2, null, this.c, false);
            sw6Var2.setCustomRightImage(2131232207);
            sw6Var2.setNameColor(ord.v0(null, ord.Wg, false));
            int v0 = ord.v0(null, ord.Ug, false);
            int v02 = ord.v0(null, ord.Yg, false);
            sw6Var2.S = true;
            sw6Var2.L = v0;
            sw6Var2.M = v02;
            sw6Var2.setDividerColor(ord.ch);
            sw6Var = sw6Var2;
        }
        return new pp9(sw6Var);
    }
}
