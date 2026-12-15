package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class ny5 extends zf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final qy5 n;

    public ny5(qy5 qy5Var, Context context) {
        this.n = qy5Var;
        this.c = context;
    }

    @Override
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof vz5) {
            ((vz5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f != 2) {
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
        qy5 qy5Var = this.n;
        ny5 ny5Var = qy5Var.s;
        if (ny5Var != null && !qy5Var.y) {
            int b = ny5Var.b();
            tcb tcbVar = qy5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            tcbVar.setVisibility(i);
        }
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        yx2 yx2Var;
        CharSequence charSequence;
        if (bh9Var.f == 0) {
            vz5 vz5Var = (vz5) bh9Var.a;
            boolean z = this.h;
            qy5 qy5Var = this.n;
            if (z) {
                yx2Var = (yx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                yx2Var = (yx2) qy5Var.w.get(i - 2);
                charSequence = null;
            }
            vz5Var.a(yx2Var, charSequence);
            boolean containsKey = qy5Var.E.containsKey(yx2Var.b);
            yi2 yi2Var = vz5Var.e;
            if (yi2Var != null) {
                yi2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        pub pubVar;
        Context context = this.c;
        if (i == 1) {
            pub pubVar2 = new pub(context);
            int i2 = vxb.A6;
            pubVar2.g(i2, i2);
            pubVar2.u(fi6.M0(2131745061, null), "", false, 2131232375, false);
            pubVar = pubVar2;
        } else if (i == 2) {
            pubVar = new wla(context, (ms9) null);
        } else {
            pubVar = new vz5(context, true);
        }
        return new bh9(pubVar);
    }
}
