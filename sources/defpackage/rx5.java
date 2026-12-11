package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class rx5 extends xe9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final ux5 n;

    public rx5(ux5 ux5Var, Context context) {
        this.n = ux5Var;
        this.c = context;
    }

    @Override
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof zy5) {
            ((zy5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f != 2) {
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
            lf4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new m03(this, str, (byte) 1), 200L, 300L);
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
        ux5 ux5Var = this.n;
        rx5 rx5Var = ux5Var.s;
        if (rx5Var != null && !ux5Var.y) {
            int b = rx5Var.b();
            gbb gbbVar = ux5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            gbbVar.setVisibility(i);
        }
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        mx2 mx2Var;
        CharSequence charSequence;
        if (zf9Var.f == 0) {
            zy5 zy5Var = (zy5) zf9Var.a;
            boolean z = this.h;
            ux5 ux5Var = this.n;
            if (z) {
                mx2Var = (mx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                mx2Var = (mx2) ux5Var.w.get(i - 2);
                charSequence = null;
            }
            zy5Var.a(mx2Var, charSequence);
            boolean containsKey = ux5Var.E.containsKey(mx2Var.b);
            mi2 mi2Var = zy5Var.e;
            if (mi2Var != null) {
                mi2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        btb btbVar;
        Context context = this.c;
        if (i == 1) {
            btb btbVar2 = new btb(context);
            int i2 = jwb.G6;
            btbVar2.g(i2, i2);
            btbVar2.u(jh6.M0(2131745077, null), "", false, 2131232375, false);
            btbVar = btbVar2;
        } else if (i == 2) {
            btbVar = new mka(context, (gp9) null);
        } else {
            btbVar = new zy5(context, true);
        }
        return new zf9(btbVar);
    }
}
