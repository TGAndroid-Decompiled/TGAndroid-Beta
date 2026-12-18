package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class vo5 extends an9 {
    public final Context c;
    public final ica d;
    public to5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final wo5 x;

    public vo5(wo5 wo5Var, Context context) {
        this.x = wo5Var;
        this.c = context;
        ica icaVar = new ica(true);
        this.d = icaVar;
        icaVar.a = new uo5(this);
    }

    @Override
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override
    public final boolean D(co9 co9Var) {
        View view = co9Var.a;
        if ((!(view instanceof ov6) || !this.x.Y1.contains(Long.valueOf(((ov6) view).getUserId()))) && co9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.f;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        if (i != this.w && i != this.s) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void f() {
        this.f = 1;
        ica icaVar = this.d;
        int size = icaVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = icaVar.e.size();
        if (size2 != 0) {
            int i2 = this.f;
            this.w = i2;
            this.f = size2 + 1 + i2;
        } else {
            this.w = -1;
        }
        int i3 = this.f;
        this.f = i3 + 1;
        this.r = i3;
        super.f();
    }

    @Override
    public final void t(defpackage.co9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vo5.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        ov6 ov6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    ov6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new on9(-1, cm.M(56.0f)));
                    ov6Var = view;
                }
            } else {
                ?? og5Var = new og5(context, null);
                m7c.h(j6c.Sg, null, og5Var);
                og5Var.setTextColor(j6c.zh);
                ov6Var = og5Var;
            }
        } else {
            ov6 ov6Var2 = new ov6(this.c, 2, 2, false, null);
            ov6Var2.setCustomRightImage(2131232206);
            ov6Var2.setNameColor(j6c.v0(null, j6c.Wg, false));
            int v0 = j6c.v0(null, j6c.Ug, false);
            int v02 = j6c.v0(null, j6c.Yg, false);
            ov6Var2.S = true;
            ov6Var2.L = v0;
            ov6Var2.M = v02;
            ov6Var2.setDividerColor(j6c.ch);
            ov6Var = ov6Var2;
        }
        return new co9(ov6Var);
    }
}
