package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class dz5 extends ai9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final gz5 n;

    public dz5(gz5 gz5Var, Context context) {
        this.n = gz5Var;
        this.c = context;
    }

    @Override
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof l06) {
            ((l06) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f != 2) {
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
            zf4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new w03(this, str, (byte) 1), 200L, 300L);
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
        gz5 gz5Var = this.n;
        dz5 dz5Var = gz5Var.s;
        if (dz5Var != null && !gz5Var.y) {
            int b = dz5Var.b();
            teb tebVar = gz5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            tebVar.setVisibility(i);
        }
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        vx2 vx2Var;
        CharSequence charSequence;
        if (cj9Var.f == 0) {
            l06 l06Var = (l06) cj9Var.a;
            boolean z = this.h;
            gz5 gz5Var = this.n;
            if (z) {
                vx2Var = (vx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                vx2Var = (vx2) gz5Var.w.get(i - 2);
                charSequence = null;
            }
            l06Var.a(vx2Var, charSequence);
            boolean containsKey = gz5Var.E.containsKey(vx2Var.b);
            yi2 yi2Var = l06Var.e;
            if (yi2Var != null) {
                yi2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        gxb gxbVar;
        Context context = this.c;
        if (i == 1) {
            gxb gxbVar2 = new gxb(context);
            int i2 = p0c.A6;
            gxbVar2.g(i2, i2);
            gxbVar2.u(wi6.M0(2131745011, null), "", false, 2131232379, false);
            gxbVar = gxbVar2;
        } else if (i == 2) {
            gxbVar = new aoa(context, (nu9) null);
        } else {
            gxbVar = new l06(context, true);
        }
        return new cj9(gxbVar);
    }
}
