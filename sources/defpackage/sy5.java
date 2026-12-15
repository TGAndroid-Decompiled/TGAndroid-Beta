package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class sy5 extends fg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final vy5 n;

    public sy5(vy5 vy5Var, Context context) {
        this.n = vy5Var;
        this.c = context;
    }

    @Override
    public final void A(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof a06) {
            ((a06) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f != 2) {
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
            cg4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new z03(this, str, (byte) 1), 200L, 300L);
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
        vy5 vy5Var = this.n;
        sy5 sy5Var = vy5Var.s;
        if (sy5Var != null && !vy5Var.y) {
            int b = sy5Var.b();
            zcb zcbVar = vy5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            zcbVar.setVisibility(i);
        }
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        yx2 yx2Var;
        CharSequence charSequence;
        if (hh9Var.f == 0) {
            a06 a06Var = (a06) hh9Var.a;
            boolean z = this.h;
            vy5 vy5Var = this.n;
            if (z) {
                yx2Var = (yx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                yx2Var = (yx2) vy5Var.w.get(i - 2);
                charSequence = null;
            }
            a06Var.a(yx2Var, charSequence);
            boolean containsKey = vy5Var.E.containsKey(yx2Var.b);
            yi2 yi2Var = a06Var.e;
            if (yi2Var != null) {
                yi2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        avb avbVar;
        Context context = this.c;
        if (i == 1) {
            avb avbVar2 = new avb(context);
            int i2 = gyb.A6;
            avbVar2.g(i2, i2);
            avbVar2.u(ki6.M0(2131745061, null), "", false, 2131232375, false);
            avbVar = avbVar2;
        } else if (i == 2) {
            avbVar = new cma(context, (ss9) null);
        } else {
            avbVar = new a06(context, true);
        }
        return new hh9(avbVar);
    }
}
