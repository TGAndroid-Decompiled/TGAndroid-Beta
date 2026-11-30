package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class hu5 extends qa9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final ku5 n;

    public hu5(ku5 ku5Var, Context context) {
        this.n = ku5Var;
        this.c = context;
    }

    @Override
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof pv5) {
            ((pv5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f != 2) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new ty2(this, str, (byte) 1), 200L, 300L);
    }

    @Override
    public final int b() {
        if (this.h) {
            return this.d.size();
        }
        return this.n.w.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (!this.h) {
            if (i == 0) {
                return 1;
            }
            if (i == 1) {
                return 2;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void f() {
        int i;
        super.f();
        ku5 ku5Var = this.n;
        hu5 hu5Var = ku5Var.s;
        if (hu5Var != null && !ku5Var.y) {
            int b = hu5Var.b();
            u6b u6bVar = ku5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            u6bVar.setVisibility(i);
        }
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        tv2 tv2Var;
        CharSequence charSequence;
        if (ub9Var.f == 0) {
            pv5 pv5Var = (pv5) ub9Var.a;
            boolean z = this.h;
            ku5 ku5Var = this.n;
            if (z) {
                tv2Var = (tv2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                tv2Var = (tv2) ku5Var.w.get(i - 2);
                charSequence = null;
            }
            pv5Var.a(tv2Var, charSequence);
            boolean containsKey = ku5Var.E.containsKey(tv2Var.b);
            yg2 yg2Var = pv5Var.e;
            if (yg2Var != null) {
                yg2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        pob pobVar;
        Context context = this.c;
        if (i == 1) {
            pob pobVar2 = new pob(context);
            int i2 = xrb.G6;
            pobVar2.g(i2, i2);
            pobVar2.u(xd6.M0(2131745147, null), "", false, 2131232373, false);
            pobVar = pobVar2;
        } else if (i == 2) {
            pobVar = new kga(context, (jl9) null);
        } else {
            pobVar = new pv5(context, true);
        }
        return new ub9(pobVar);
    }
}
