package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ch1 extends gi9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final fh1 n;

    public ch1(fh1 fh1Var, Context context) {
        this.n = fh1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        fh1 fh1Var = this.n;
        ArrayList arrayList = fh1Var.q0;
        if (!arrayList.isEmpty()) {
            if (!fh1Var.s0) {
                int i = this.d;
                this.d = i + 1;
                this.e = i;
            } else {
                this.e = -1;
            }
            int i2 = this.d;
            this.f = i2;
            int size = arrayList.size() + i2;
            this.d = size;
            this.h = size;
            return;
        }
        this.e = -1;
        this.f = -1;
        this.h = -1;
    }

    @Override
    public final int b() {
        return this.d;
    }

    @Override
    public final long c(int i) {
        if (i >= this.f && i < this.h) {
            ArrayList arrayList = this.n.q0;
            return ((fc7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
        } else if (i == this.e) {
            return 2L;
        } else {
            return 5L;
        }
    }

    @Override
    public final int d(int i) {
        if (i >= this.f && i < this.h) {
            ArrayList arrayList = this.n.q0;
            return ac2.c((fc7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).ordinal();
        }
        ac2 ac2Var = ac2.a;
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.cj9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch1.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        k0c k0cVar;
        ge2 ge2Var;
        int i2;
        View yd2Var;
        fh1 fh1Var = this.n;
        ArrayList arrayList = fh1Var.h;
        ac2 ac2Var = ac2.M[i];
        ac2 ac2Var2 = ac2.a;
        Context context = this.c;
        if (ac2Var == ac2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) fh1Var).currentAccount;
                yd2Var = new yd2(context, i2);
            } else {
                arrayList.remove(0);
                yd2Var = (View) arrayList.get(0);
            }
            yd2 yd2Var2 = (yd2) yd2Var;
            yd2Var2.setDelegate(new yg1(this));
            yd2Var2.setAllowAssistant(true);
            ge2Var = yd2Var;
        } else if (ac2Var.b()) {
            im1 B = im1.B(context, ac2Var, false, null);
            B.setAlwaysVisibleToUser(true);
            B.setDelegate(new ah1(this));
            ge2Var = B;
        } else if (ac2Var == ac2.c) {
            ge2Var = new jh2(context, null);
        } else if (ac2Var == ac2.s) {
            k0cVar = ((e) fh1Var).resourceProvider;
            ge2 ge2Var2 = new ge2(context, k0cVar);
            ge2Var2.setDelegate(new mnd(this, (byte) 16));
            ge2Var = ge2Var2;
        } else {
            ge2Var = new cd2(context, null);
        }
        return j47.h(ge2Var, ge2Var, -1, -2);
    }

    @Override
    public final void y(cj9 cj9Var) {
        View view = cj9Var.a;
        if ((view instanceof yd2) || (view instanceof im1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new bh1(this, view, cj9Var, (byte) 0));
        }
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.getMessageObject();
            yd2Var.setBackgroundDrawable(null);
            yd2Var.y3(true, false);
            yd2Var.setHighlighted(false);
        }
    }
}
