package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class jz5 extends bh9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final mz5 n;

    public jz5(mz5 mz5Var, Context context) {
        this.n = mz5Var;
        this.c = context;
    }

    @Override
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof m06) {
            ((m06) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f != 2) {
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
            ug4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new f03(this, str, (byte) 1), 200L, 300L);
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
        mz5 mz5Var = this.n;
        jz5 jz5Var = mz5Var.s;
        if (jz5Var != null && !mz5Var.y) {
            int b = jz5Var.b();
            scb scbVar = mz5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            scbVar.setVisibility(i);
        }
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        gx2 gx2Var;
        CharSequence charSequence;
        if (ci9Var.f == 0) {
            m06 m06Var = (m06) ci9Var.a;
            boolean z = this.h;
            mz5 mz5Var = this.n;
            if (z) {
                gx2Var = (gx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                gx2Var = (gx2) mz5Var.w.get(i - 2);
                charSequence = null;
            }
            m06Var.a(gx2Var, charSequence);
            boolean containsKey = mz5Var.H.containsKey(gx2Var.b);
            ki2 ki2Var = m06Var.e;
            if (ki2Var != null) {
                ki2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        pie pieVar;
        Context context = this.c;
        if (i == 1) {
            pie pieVar2 = new pie(context);
            int i2 = yle.A6;
            pieVar2.g(i2, i2);
            pieVar2.u(fj6.M0(2131744950, null), "", false, 2131232380, false);
            pieVar = pieVar2;
        } else if (i == 2) {
            pieVar = new tma(context, (y69) null);
        } else {
            pieVar = new m06(context, true);
        }
        return new ci9(pieVar);
    }
}
