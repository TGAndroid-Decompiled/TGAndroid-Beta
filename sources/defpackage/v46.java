package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class v46 extends no9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final y46 n;

    public v46(y46 y46Var, Context context) {
        this.n = y46Var;
        this.c = context;
    }

    @Override
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof d66) {
            ((d66) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f != 2) {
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
            mk4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new y23(this, str, (byte) 1), 200L, 300L);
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
        y46 y46Var = this.n;
        v46 v46Var = y46Var.s;
        if (v46Var != null && !y46Var.y) {
            int b = v46Var.b();
            hmb hmbVar = y46Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            hmbVar.setVisibility(i);
        }
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        yz2 yz2Var;
        CharSequence charSequence;
        if (pp9Var.f == 0) {
            d66 d66Var = (d66) pp9Var.a;
            boolean z = this.h;
            y46 y46Var = this.n;
            if (z) {
                yz2Var = (yz2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                yz2Var = (yz2) y46Var.w.get(i - 2);
                charSequence = null;
            }
            d66Var.a(yz2Var, charSequence);
            boolean containsKey = y46Var.H.containsKey(yz2Var.b);
            wk2 wk2Var = d66Var.e;
            if (wk2Var != null) {
                wk2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        hod hodVar;
        Context context = this.c;
        if (i == 1) {
            hod hodVar2 = new hod(context);
            int i2 = ord.A6;
            hodVar2.g(i2, i2);
            hodVar2.u(qo6.M0(2131744983, null), "", false, 2131232380, false);
            hodVar = hodVar2;
        } else if (i == 2) {
            hodVar = new iva(context, (de9) null);
        } else {
            hodVar = new d66(context, true);
        }
        return new pp9(hodVar);
    }
}
