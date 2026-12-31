package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class fh5 extends qb9 {
    public final Context c;
    public final sz9 d;
    public eh5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final gh5 x;

    public fh5(gh5 gh5Var, Context context) {
        this.x = gh5Var;
        this.c = context;
        sz9 sz9Var = new sz9(true);
        this.d = sz9Var;
        sz9Var.a = new bn3(this, (byte) 10);
    }

    @Override
    public final void A(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof nn6) {
            ((nn6) view).a();
        }
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        View view = rc9Var.a;
        if ((!(view instanceof nn6) || !this.x.Y1.contains(Long.valueOf(((nn6) view).getUserId()))) && rc9Var.f == 0) {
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
        sz9 sz9Var = this.d;
        int size = sz9Var.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = sz9Var.e.size();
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
    public final void t(defpackage.rc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh5.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        nn6 nn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    nn6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new dc9(-1, pm.M(56.0f)));
                    nn6Var = view;
                }
            } else {
                ?? qa5Var = new qa5(context, null);
                bwe.h(ave.Sg, null, qa5Var);
                qa5Var.setTextColor(ave.zh);
                nn6Var = qa5Var;
            }
        } else {
            nn6 nn6Var2 = new nn6(2, 2, null, this.c, false);
            nn6Var2.setCustomRightImage(2131232207);
            nn6Var2.setNameColor(ave.v0(null, ave.Wg, false));
            int v0 = ave.v0(null, ave.Ug, false);
            int v02 = ave.v0(null, ave.Yg, false);
            nn6Var2.S = true;
            nn6Var2.L = v0;
            nn6Var2.M = v02;
            nn6Var2.setDividerColor(ave.ch);
            nn6Var = nn6Var2;
        }
        return new rc9(nn6Var);
    }
}
