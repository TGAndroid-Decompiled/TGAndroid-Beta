package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class ow5 extends be9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final rw5 n;

    public ow5(rw5 rw5Var, Context context) {
        this.n = rw5Var;
        this.c = context;
    }

    @Override
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof wx5) {
            ((wx5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f != 2) {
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
            if4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new k03(this, str, (byte) 1), 200L, 300L);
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
        rw5 rw5Var = this.n;
        ow5 ow5Var = rw5Var.s;
        if (ow5Var != null && !rw5Var.y) {
            int b = ow5Var.b();
            pab pabVar = rw5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            pabVar.setVisibility(i);
        }
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        kx2 kx2Var;
        CharSequence charSequence;
        if (ef9Var.f == 0) {
            wx5 wx5Var = (wx5) ef9Var.a;
            boolean z = this.h;
            rw5 rw5Var = this.n;
            if (z) {
                kx2Var = (kx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                kx2Var = (kx2) rw5Var.w.get(i - 2);
                charSequence = null;
            }
            wx5Var.a(kx2Var, charSequence);
            boolean containsKey = rw5Var.E.containsKey(kx2Var.b);
            ii2 ii2Var = wx5Var.e;
            if (ii2Var != null) {
                ii2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        ksb ksbVar;
        Context context = this.c;
        if (i == 1) {
            ksb ksbVar2 = new ksb(context);
            int i2 = svb.G6;
            ksbVar2.g(i2, i2);
            ksbVar2.u(fg6.M0(2131745100, null), "", false, 2131232373, false);
            ksbVar = ksbVar2;
        } else if (i == 2) {
            ksbVar = new xja(context, (to9) null);
        } else {
            ksbVar = new wx5(context, true);
        }
        return new ef9(ksbVar);
    }
}
