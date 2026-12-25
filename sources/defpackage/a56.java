package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class a56 extends tn9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final d56 n;

    public a56(d56 d56Var, Context context) {
        this.n = d56Var;
        this.c = context;
    }

    @Override
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof i66) {
            ((i66) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f != 2) {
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
            rk4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new e33(this, str, (byte) 1), 200L, 300L);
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
        d56 d56Var = this.n;
        a56 a56Var = d56Var.s;
        if (a56Var != null && !d56Var.y) {
            int b = a56Var.b();
            plb plbVar = d56Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            plbVar.setVisibility(i);
        }
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        e03 e03Var;
        CharSequence charSequence;
        if (vo9Var.f == 0) {
            i66 i66Var = (i66) vo9Var.a;
            boolean z = this.h;
            d56 d56Var = this.n;
            if (z) {
                e03Var = (e03) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                e03Var = (e03) d56Var.w.get(i - 2);
                charSequence = null;
            }
            i66Var.a(e03Var, charSequence);
            boolean containsKey = d56Var.H.containsKey(e03Var.b);
            dl2 dl2Var = i66Var.e;
            if (dl2Var != null) {
                dl2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        w3c w3cVar;
        Context context = this.c;
        if (i == 1) {
            w3c w3cVar2 = new w3c(context);
            int i2 = d7c.A6;
            w3cVar2.g(i2, i2);
            w3cVar2.u(uo6.M0(2131744983, null), "", false, 2131232380, false);
            w3cVar = w3cVar2;
        } else if (i == 2) {
            w3cVar = new qua(context, (hd9) null);
        } else {
            w3cVar = new i66(context, true);
        }
        return new vo9(w3cVar);
    }
}
