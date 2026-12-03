package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class kh5 extends kc9 {
    public final Context c;
    public final b1a d;
    public ih5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final lh5 x;

    public kh5(lh5 lh5Var, Context context) {
        this.x = lh5Var;
        this.c = context;
        b1a b1aVar = new b1a(true);
        this.d = b1aVar;
        b1aVar.a = new jh5(this);
    }

    @Override
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof kn6) {
            ((kn6) view).a();
        }
    }

    @Override
    public final boolean D(od9 od9Var) {
        View view = od9Var.a;
        if ((!(view instanceof kn6) || !this.x.V1.contains(Long.valueOf(((kn6) view).getUserId()))) && od9Var.f == 0) {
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
        b1a b1aVar = this.d;
        int size = b1aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = b1aVar.e.size();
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
    public final void t(defpackage.od9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh5.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        kn6 kn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    kn6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new ad9(-1, ol.M(56.0f)));
                    kn6Var = view;
                }
            } else {
                ?? g95Var = new g95(context, null);
                uub.h(wtb.ah, null, g95Var);
                g95Var.setTextColor(wtb.Hh);
                kn6Var = g95Var;
            }
        } else {
            kn6 kn6Var2 = new kn6(this.c, 2, 2, false, null);
            kn6Var2.setCustomRightImage(2131232200);
            kn6Var2.setNameColor(wtb.w0(null, wtb.eh, false));
            int w0 = wtb.w0(null, wtb.ch, false);
            int w02 = wtb.w0(null, wtb.gh, false);
            kn6Var2.P = true;
            kn6Var2.I = w0;
            kn6Var2.J = w02;
            kn6Var2.setDividerColor(wtb.kh);
            kn6Var = kn6Var2;
        }
        return new od9(kn6Var);
    }
}
