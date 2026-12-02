package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class aw5 extends lc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final dw5 n;

    public aw5(dw5 dw5Var, Context context) {
        this.n = dw5Var;
        this.c = context;
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ix5) {
            ((ix5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f != 2) {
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
            ve4.g(e, true);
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
        dw5 dw5Var = this.n;
        aw5 aw5Var = dw5Var.s;
        if (aw5Var != null && !dw5Var.y) {
            int b = aw5Var.b();
            t8b t8bVar = dw5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            t8bVar.setVisibility(i);
        }
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        fx2 fx2Var;
        CharSequence charSequence;
        if (pd9Var.f == 0) {
            ix5 ix5Var = (ix5) pd9Var.a;
            boolean z = this.h;
            dw5 dw5Var = this.n;
            if (z) {
                fx2Var = (fx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                fx2Var = (fx2) dw5Var.w.get(i - 2);
                charSequence = null;
            }
            ix5Var.a(fx2Var, charSequence);
            boolean containsKey = dw5Var.E.containsKey(fx2Var.b);
            di2 di2Var = ix5Var.e;
            if (di2Var != null) {
                di2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        qqb qqbVar;
        Context context = this.c;
        if (i == 1) {
            qqb qqbVar2 = new qqb(context);
            int i2 = xtb.G6;
            qqbVar2.g(i2, i2);
            qqbVar2.u(pf6.M0(2131745142, null), "", false, 2131232373, false);
            qqbVar = qqbVar2;
        } else if (i == 2) {
            qqbVar = new fia(context, (dn9) null);
        } else {
            qqbVar = new ix5(context, true);
        }
        return new pd9(qqbVar);
    }
}
