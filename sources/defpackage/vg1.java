package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class vg1 extends sc9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final yg1 n;

    public vg1(yg1 yg1Var, Context context) {
        this.n = yg1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        yg1 yg1Var = this.n;
        ArrayList arrayList = yg1Var.q0;
        if (!arrayList.isEmpty()) {
            if (!yg1Var.s0) {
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
            return ((u87) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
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
            return ((u87) arrayList.get((arrayList.size() - (i - this.f)) - 1)).U;
        }
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.pd9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg1.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        stb stbVar;
        ud2 ud2Var;
        int i2;
        View view;
        yg1 yg1Var = this.n;
        ArrayList arrayList = yg1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) yg1Var).currentAccount;
                view = new md2(context, i2);
            } else {
                arrayList.remove(0);
                view = (View) arrayList.get(0);
            }
            md2 md2Var = (md2) view;
            md2Var.setDelegate(new qg1(this));
            md2Var.setAllowAssistant(true);
            ud2Var = view;
        } else if (i == 1) {
            fm1 fm1Var = new fm1(context);
            fm1Var.setDelegate(new tg1(this));
            ud2Var = fm1Var;
        } else if (i == 2) {
            ud2Var = new sg2(context, null);
        } else if (i == 10) {
            stbVar = ((e) yg1Var).resourceProvider;
            ud2 ud2Var2 = new ud2(context, stbVar);
            ud2Var2.setDelegate(new rfd(this));
            ud2Var = ud2Var2;
        } else {
            ud2Var = new rc2(context, null);
        }
        return x07.h(ud2Var, ud2Var, -1, -2);
    }

    @Override
    public final void y(pd9 pd9Var) {
        View view = pd9Var.a;
        if ((view instanceof md2) || (view instanceof fm1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new ug1(this, view, pd9Var, (byte) 0));
        }
        if (view instanceof md2) {
            md2 md2Var = (md2) view;
            md2Var.getMessageObject();
            md2Var.setBackgroundDrawable(null);
            md2Var.n3(true, false);
            md2Var.setHighlighted(false);
        }
    }
}
