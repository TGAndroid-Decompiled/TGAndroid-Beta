package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class fv5 extends tb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final iv5 n;

    public fv5(iv5 iv5Var, Context context) {
        this.n = iv5Var;
        this.c = context;
    }

    @Override
    public final void A(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof nw5) {
            ((nw5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f != 2) {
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
            zd4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new mz2(this, str, (byte) 1), 200L, 300L);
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
        iv5 iv5Var = this.n;
        fv5 fv5Var = iv5Var.s;
        if (fv5Var != null && !iv5Var.y) {
            int b = fv5Var.b();
            a8b a8bVar = iv5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            a8bVar.setVisibility(i);
        }
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        mw2 mw2Var;
        CharSequence charSequence;
        if (zc9Var.f == 0) {
            nw5 nw5Var = (nw5) zc9Var.a;
            boolean z = this.h;
            iv5 iv5Var = this.n;
            if (z) {
                mw2Var = (mw2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                mw2Var = (mw2) iv5Var.w.get(i - 2);
                charSequence = null;
            }
            nw5Var.a(mw2Var, charSequence);
            boolean containsKey = iv5Var.E.containsKey(mw2Var.b);
            qh2 qh2Var = nw5Var.e;
            if (qh2Var != null) {
                qh2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        xpb xpbVar;
        Context context = this.c;
        if (i == 1) {
            xpb xpbVar2 = new xpb(context);
            int i2 = etb.G6;
            xpbVar2.g(i2, i2);
            xpbVar2.u(ue6.M0(2131745142, null), "", false, 2131232373, false);
            xpbVar = xpbVar2;
        } else if (i == 2) {
            xpbVar = new pha(context, (nm9) null);
        } else {
            xpbVar = new nw5(context, true);
        }
        return new zc9(xpbVar);
    }
}
