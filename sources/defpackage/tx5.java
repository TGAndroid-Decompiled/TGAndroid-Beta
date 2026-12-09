package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class tx5 extends gf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final wx5 n;

    public tx5(wx5 wx5Var, Context context) {
        this.n = wx5Var;
        this.c = context;
    }

    @Override
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof bz5) {
            ((bz5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f != 2) {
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
            mf4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new p03(this, str, (byte) 1), 200L, 300L);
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
        wx5 wx5Var = this.n;
        tx5 tx5Var = wx5Var.s;
        if (tx5Var != null && !wx5Var.y) {
            int b = tx5Var.b();
            kbb kbbVar = wx5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            kbbVar.setVisibility(i);
        }
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        px2 px2Var;
        CharSequence charSequence;
        if (ig9Var.f == 0) {
            bz5 bz5Var = (bz5) ig9Var.a;
            boolean z = this.h;
            wx5 wx5Var = this.n;
            if (z) {
                px2Var = (px2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                px2Var = (px2) wx5Var.w.get(i - 2);
                charSequence = null;
            }
            bz5Var.a(px2Var, charSequence);
            boolean containsKey = wx5Var.E.containsKey(px2Var.b);
            mi2 mi2Var = bz5Var.e;
            if (mi2Var != null) {
                mi2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        gtb gtbVar;
        Context context = this.c;
        if (i == 1) {
            gtb gtbVar2 = new gtb(context);
            int i2 = nwb.G6;
            gtbVar2.g(i2, i2);
            gtbVar2.u(kh6.M0(2131745091, null), "", false, 2131232375, false);
            gtbVar = gtbVar2;
        } else if (i == 2) {
            gtbVar = new ska(context, (op9) null);
        } else {
            gtbVar = new bz5(context, true);
        }
        return new ig9(gtbVar);
    }
}
