package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class qy5 extends dg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final ty5 n;

    public qy5(ty5 ty5Var, Context context) {
        this.n = ty5Var;
        this.c = context;
    }

    @Override
    public final void A(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof yz5) {
            ((yz5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f != 2) {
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
            cg4.g(e, true);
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
        ty5 ty5Var = this.n;
        qy5 qy5Var = ty5Var.s;
        if (qy5Var != null && !ty5Var.y) {
            int b = qy5Var.b();
            xcb xcbVar = ty5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            xcbVar.setVisibility(i);
        }
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        yx2 yx2Var;
        CharSequence charSequence;
        if (fh9Var.f == 0) {
            yz5 yz5Var = (yz5) fh9Var.a;
            boolean z = this.h;
            ty5 ty5Var = this.n;
            if (z) {
                yx2Var = (yx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                yx2Var = (yx2) ty5Var.w.get(i - 2);
                charSequence = null;
            }
            yz5Var.a(yx2Var, charSequence);
            boolean containsKey = ty5Var.E.containsKey(yx2Var.b);
            yi2 yi2Var = yz5Var.e;
            if (yi2Var != null) {
                yi2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        yub yubVar;
        Context context = this.c;
        if (i == 1) {
            yub yubVar2 = new yub(context);
            int i2 = eyb.A6;
            yubVar2.g(i2, i2);
            yubVar2.u(ii6.M0(2131745061, null), "", false, 2131232375, false);
            yubVar = yubVar2;
        } else if (i == 2) {
            yubVar = new ama(context, (qs9) null);
        } else {
            yubVar = new yz5(context, true);
        }
        return new fh9(yubVar);
    }
}
