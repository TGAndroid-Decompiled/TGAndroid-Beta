package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class bk5 extends dg9 {
    public final Context c;
    public final q4a d;
    public zj5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final ck5 x;

    public bk5(ck5 ck5Var, Context context) {
        this.x = ck5Var;
        this.c = context;
        q4a q4aVar = new q4a(true);
        this.d = q4aVar;
        q4aVar.a = new ak5(this);
    }

    @Override
    public final void A(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof fq6) {
            ((fq6) view).a();
        }
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        View view = fh9Var.a;
        if ((!(view instanceof fq6) || !this.x.V1.contains(Long.valueOf(((fq6) view).getUserId()))) && fh9Var.f == 0) {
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
        q4a q4aVar = this.d;
        int size = q4aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = q4aVar.e.size();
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
    public final void t(defpackage.fh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk5.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        fq6 fq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    fq6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new rg9(-1, bm.M(56.0f)));
                    fq6Var = view;
                }
            } else {
                ?? vb5Var = new vb5(context, null);
                gzb.h(eyb.Sg, null, vb5Var);
                vb5Var.setTextColor(eyb.zh);
                fq6Var = vb5Var;
            }
        } else {
            fq6 fq6Var2 = new fq6(this.c, 2, 2, false, null);
            fq6Var2.setCustomRightImage(2131232202);
            fq6Var2.setNameColor(eyb.v0(null, eyb.Wg, false));
            int v0 = eyb.v0(null, eyb.Ug, false);
            int v02 = eyb.v0(null, eyb.Yg, false);
            fq6Var2.P = true;
            fq6Var2.I = v0;
            fq6Var2.J = v02;
            fq6Var2.setDividerColor(eyb.ch);
            fq6Var = fq6Var2;
        }
        return new fh9(fq6Var);
    }
}
