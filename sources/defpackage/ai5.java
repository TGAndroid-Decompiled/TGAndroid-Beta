package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class ai5 extends be9 {
    public final Context c;
    public final u2a d;
    public yh5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final bi5 x;

    public ai5(bi5 bi5Var, Context context) {
        this.x = bi5Var;
        this.c = context;
        u2a u2aVar = new u2a(true);
        this.d = u2aVar;
        u2aVar.a = new zh5(this);
    }

    @Override
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        View view = ef9Var.a;
        if ((!(view instanceof co6) || !this.x.V1.contains(Long.valueOf(((co6) view).getUserId()))) && ef9Var.f == 0) {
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
        u2a u2aVar = this.d;
        int size = u2aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = u2aVar.e.size();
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
    public final void t(defpackage.ef9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai5.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        co6 co6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    co6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new qe9(-1, ul.M(56.0f)));
                    co6Var = view;
                }
            } else {
                ?? w95Var = new w95(context, null);
                qwb.h(svb.Yg, null, w95Var);
                w95Var.setTextColor(svb.Fh);
                co6Var = w95Var;
            }
        } else {
            co6 co6Var2 = new co6(this.c, 2, 2, false, null);
            co6Var2.setCustomRightImage(2131232200);
            co6Var2.setNameColor(svb.x0(null, svb.ch, false));
            int x0 = svb.x0(null, svb.ah, false);
            int x02 = svb.x0(null, svb.eh, false);
            co6Var2.P = true;
            co6Var2.I = x0;
            co6Var2.J = x02;
            co6Var2.setDividerColor(svb.ih);
            co6Var = co6Var2;
        }
        return new ef9(co6Var);
    }
}
