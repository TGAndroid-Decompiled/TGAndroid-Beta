package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class gv5 extends sb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final jv5 n;

    public gv5(jv5 jv5Var, Context context) {
        this.n = jv5Var;
        this.c = context;
    }

    @Override
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof ow5) {
            ((ow5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f != 2) {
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
            ae4.g(e, true);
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
        jv5 jv5Var = this.n;
        gv5 gv5Var = jv5Var.s;
        if (gv5Var != null && !jv5Var.y) {
            int b = gv5Var.b();
            z7b z7bVar = jv5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            z7bVar.setVisibility(i);
        }
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        mw2 mw2Var;
        CharSequence charSequence;
        if (yc9Var.f == 0) {
            ow5 ow5Var = (ow5) yc9Var.a;
            boolean z = this.h;
            jv5 jv5Var = this.n;
            if (z) {
                mw2Var = (mw2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                mw2Var = (mw2) jv5Var.w.get(i - 2);
                charSequence = null;
            }
            ow5Var.a(mw2Var, charSequence);
            boolean containsKey = jv5Var.E.containsKey(mw2Var.b);
            qh2 qh2Var = ow5Var.e;
            if (qh2Var != null) {
                qh2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        vpb vpbVar;
        Context context = this.c;
        if (i == 1) {
            vpb vpbVar2 = new vpb(context);
            int i2 = ctb.G6;
            vpbVar2.g(i2, i2);
            vpbVar2.u(ve6.M0(2131745147, null), "", false, 2131232373, false);
            vpbVar = vpbVar2;
        } else if (i == 2) {
            vpbVar = new oha(context, (mm9) null);
        } else {
            vpbVar = new ow5(context, true);
        }
        return new yc9(vpbVar);
    }
}
