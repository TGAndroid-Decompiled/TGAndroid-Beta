package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class jw5 extends sd9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final mw5 n;

    public jw5(mw5 mw5Var, Context context) {
        this.n = mw5Var;
        this.c = context;
    }

    @Override
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof rx5) {
            ((rx5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f != 2) {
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
            ef4.g(e, true);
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
        mw5 mw5Var = this.n;
        jw5 jw5Var = mw5Var.s;
        if (jw5Var != null && !mw5Var.y) {
            int b = jw5Var.b();
            gab gabVar = mw5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            gabVar.setVisibility(i);
        }
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        fx2 fx2Var;
        CharSequence charSequence;
        if (ue9Var.f == 0) {
            rx5 rx5Var = (rx5) ue9Var.a;
            boolean z = this.h;
            mw5 mw5Var = this.n;
            if (z) {
                fx2Var = (fx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                fx2Var = (fx2) mw5Var.w.get(i - 2);
                charSequence = null;
            }
            rx5Var.a(fx2Var, charSequence);
            boolean containsKey = mw5Var.E.containsKey(fx2Var.b);
            di2 di2Var = rx5Var.e;
            if (di2Var != null) {
                di2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        dsb dsbVar;
        Context context = this.c;
        if (i == 1) {
            dsb dsbVar2 = new dsb(context);
            int i2 = lvb.G6;
            dsbVar2.g(i2, i2);
            dsbVar2.u(ag6.M0(2131745099, null), "", false, 2131232373, false);
            dsbVar = dsbVar2;
        } else if (i == 2) {
            dsbVar = new mja(context, (io9) null);
        } else {
            dsbVar = new rx5(context, true);
        }
        return new ue9(dsbVar);
    }
}
