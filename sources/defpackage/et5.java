package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class et5 extends k99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final ht5 n;

    public et5(ht5 ht5Var, Context context) {
        this.n = ht5Var;
        this.c = context;
    }

    @Override
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof mu5) {
            ((mu5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f != 2) {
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
            yc4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new ry2(this, str, (byte) 1), 200L, 300L);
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
        ht5 ht5Var = this.n;
        et5 et5Var = ht5Var.s;
        if (et5Var != null && !ht5Var.y) {
            int b = et5Var.b();
            o5b o5bVar = ht5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            o5bVar.setVisibility(i);
        }
    }

    @Override
    public final void t(na9 na9Var, int i) {
        rv2 rv2Var;
        CharSequence charSequence;
        if (na9Var.f == 0) {
            mu5 mu5Var = (mu5) na9Var.a;
            boolean z = this.h;
            ht5 ht5Var = this.n;
            if (z) {
                rv2Var = (rv2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                rv2Var = (rv2) ht5Var.w.get(i - 2);
                charSequence = null;
            }
            mu5Var.a(rv2Var, charSequence);
            boolean containsKey = ht5Var.E.containsKey(rv2Var.b);
            xg2 xg2Var = mu5Var.e;
            if (xg2Var != null) {
                xg2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        hnb hnbVar;
        Context context = this.c;
        if (i == 1) {
            hnb hnbVar2 = new hnb(context);
            int i2 = pqb.G6;
            hnbVar2.g(i2, i2);
            hnbVar2.u(sc6.M0(2131745147, null), "", false, 2131232373, false);
            hnbVar = hnbVar2;
        } else if (i == 2) {
            hnbVar = new efa(context, (ck9) null);
        } else {
            hnbVar = new mu5(context, true);
        }
        return new na9(hnbVar);
    }
}
