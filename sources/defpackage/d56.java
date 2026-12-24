package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class d56 extends to9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final g56 n;

    public d56(g56 g56Var, Context context) {
        this.n = g56Var;
        this.c = context;
    }

    @Override
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof l66) {
            ((l66) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f != 2) {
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
            tk4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new g33(this, str, (byte) 1), 200L, 300L);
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
        g56 g56Var = this.n;
        d56 d56Var = g56Var.s;
        if (d56Var != null && !g56Var.y) {
            int b = d56Var.b();
            omb ombVar = g56Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            ombVar.setVisibility(i);
        }
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        g03 g03Var;
        CharSequence charSequence;
        if (vp9Var.f == 0) {
            l66 l66Var = (l66) vp9Var.a;
            boolean z = this.h;
            g56 g56Var = this.n;
            if (z) {
                g03Var = (g03) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                g03Var = (g03) g56Var.w.get(i - 2);
                charSequence = null;
            }
            l66Var.a(g03Var, charSequence);
            boolean containsKey = g56Var.H.containsKey(g03Var.b);
            fl2 fl2Var = l66Var.e;
            if (fl2Var != null) {
                fl2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        c5c c5cVar;
        Context context = this.c;
        if (i == 1) {
            c5c c5cVar2 = new c5c(context);
            int i2 = l8c.A6;
            c5cVar2.g(i2, i2);
            c5cVar2.u(xo6.M0(2131744980, null), "", false, 2131232380, false);
            c5cVar = c5cVar2;
        } else if (i == 2) {
            c5cVar = new qva(context, (dg9) null);
        } else {
            c5cVar = new l66(context, true);
        }
        return new vp9(c5cVar);
    }
}
