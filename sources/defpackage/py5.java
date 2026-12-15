package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class py5 extends cg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final sy5 n;

    public py5(sy5 sy5Var, Context context) {
        this.n = sy5Var;
        this.c = context;
    }

    @Override
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof xz5) {
            ((xz5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f != 2) {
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
            bg4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new z03(this, str, (byte) 1), 200L, 300L);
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
        sy5 sy5Var = this.n;
        py5 py5Var = sy5Var.s;
        if (py5Var != null && !sy5Var.y) {
            int b = py5Var.b();
            wcb wcbVar = sy5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            wcbVar.setVisibility(i);
        }
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        yx2 yx2Var;
        CharSequence charSequence;
        if (eh9Var.f == 0) {
            xz5 xz5Var = (xz5) eh9Var.a;
            boolean z = this.h;
            sy5 sy5Var = this.n;
            if (z) {
                yx2Var = (yx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                yx2Var = (yx2) sy5Var.w.get(i - 2);
                charSequence = null;
            }
            xz5Var.a(yx2Var, charSequence);
            boolean containsKey = sy5Var.E.containsKey(yx2Var.b);
            yi2 yi2Var = xz5Var.e;
            if (yi2Var != null) {
                yi2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        wub wubVar;
        Context context = this.c;
        if (i == 1) {
            wub wubVar2 = new wub(context);
            int i2 = cyb.A6;
            wubVar2.g(i2, i2);
            wubVar2.u(hi6.M0(2131745061, null), "", false, 2131232375, false);
            wubVar = wubVar2;
        } else if (i == 2) {
            wubVar = new zla(context, (ps9) null);
        } else {
            wubVar = new xz5(context, true);
        }
        return new eh9(wubVar);
    }
}
