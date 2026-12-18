package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class v36 extends an9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final y36 n;

    public v36(y36 y36Var, Context context) {
        this.n = y36Var;
        this.c = context;
    }

    @Override
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof d56) {
            ((d56) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f != 2) {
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
            pj4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new e23(this, str, (byte) 1), 200L, 300L);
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
        y36 y36Var = this.n;
        v36 v36Var = y36Var.s;
        if (v36Var != null && !y36Var.y) {
            int b = v36Var.b();
            rkb rkbVar = y36Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            rkbVar.setVisibility(i);
        }
    }

    @Override
    public final void t(co9 co9Var, int i) {
        dz2 dz2Var;
        CharSequence charSequence;
        if (co9Var.f == 0) {
            d56 d56Var = (d56) co9Var.a;
            boolean z = this.h;
            y36 y36Var = this.n;
            if (z) {
                dz2Var = (dz2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                dz2Var = (dz2) y36Var.w.get(i - 2);
                charSequence = null;
            }
            d56Var.a(dz2Var, charSequence);
            boolean containsKey = y36Var.H.containsKey(dz2Var.b);
            ck2 ck2Var = d56Var.e;
            if (ck2Var != null) {
                ck2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        b3c b3cVar;
        Context context = this.c;
        if (i == 1) {
            b3c b3cVar2 = new b3c(context);
            int i2 = j6c.A6;
            b3cVar2.g(i2, i2);
            b3cVar2.u(on6.M0(2131745025, null), "", false, 2131232379, false);
            b3cVar = b3cVar2;
        } else if (i == 2) {
            b3cVar = new aua(context, (le9) null);
        } else {
            b3cVar = new d56(context, true);
        }
        return new co9(b3cVar);
    }
}
