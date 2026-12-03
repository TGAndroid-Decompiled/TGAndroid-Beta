package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class bw5 extends lc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final ew5 n;

    public bw5(ew5 ew5Var, Context context) {
        this.n = ew5Var;
        this.c = context;
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof jx5) {
            ((jx5) view).a.getImageReceiver().c();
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
        timer2.schedule(new g03(this, str, (byte) 1), 200L, 300L);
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
        ew5 ew5Var = this.n;
        bw5 bw5Var = ew5Var.s;
        if (bw5Var != null && !ew5Var.y) {
            int b = bw5Var.b();
            t8b t8bVar = ew5Var.r;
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
        gx2 gx2Var;
        CharSequence charSequence;
        if (pd9Var.f == 0) {
            jx5 jx5Var = (jx5) pd9Var.a;
            boolean z = this.h;
            ew5 ew5Var = this.n;
            if (z) {
                gx2Var = (gx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                gx2Var = (gx2) ew5Var.w.get(i - 2);
                charSequence = null;
            }
            jx5Var.a(gx2Var, charSequence);
            boolean containsKey = ew5Var.E.containsKey(gx2Var.b);
            ei2 ei2Var = jx5Var.e;
            if (ei2Var != null) {
                ei2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        qqb qqbVar;
        Context context = this.c;
        if (i == 1) {
            qqb qqbVar2 = new qqb(context);
            int i2 = wtb.G6;
            qqbVar2.g(i2, i2);
            qqbVar2.u(qf6.M0(2131745140, null), "", false, 2131232373, false);
            qqbVar = qqbVar2;
        } else if (i == 2) {
            qqbVar = new fia(context, (ep9) null);
        } else {
            qqbVar = new jx5(context, true);
        }
        return new pd9(qqbVar);
    }
}
