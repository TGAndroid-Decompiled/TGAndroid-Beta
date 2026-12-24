package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class cq5 extends to9 {
    public final Context c;
    public final wda d;
    public aq5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final dq5 x;

    public cq5(dq5 dq5Var, Context context) {
        this.x = dq5Var;
        this.c = context;
        wda wdaVar = new wda(true);
        this.d = wdaVar;
        wdaVar.a = new bq5(this);
    }

    @Override
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        View view = vp9Var.a;
        if ((!(view instanceof yw6) || !this.x.Y1.contains(Long.valueOf(((yw6) view).getUserId()))) && vp9Var.f == 0) {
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
        wda wdaVar = this.d;
        int size = wdaVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = wdaVar.e.size();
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
    public final void t(defpackage.vp9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq5.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        yw6 yw6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    yw6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new hp9(-1, cn.M(56.0f)));
                    yw6Var = view;
                }
            } else {
                ?? vh5Var = new vh5(context, null);
                n9c.h(l8c.Sg, null, vh5Var);
                vh5Var.setTextColor(l8c.zh);
                yw6Var = vh5Var;
            }
        } else {
            yw6 yw6Var2 = new yw6(2, 2, null, this.c, false);
            yw6Var2.setCustomRightImage(2131232207);
            yw6Var2.setNameColor(l8c.v0(null, l8c.Wg, false));
            int v0 = l8c.v0(null, l8c.Ug, false);
            int v02 = l8c.v0(null, l8c.Yg, false);
            yw6Var2.S = true;
            yw6Var2.L = v0;
            yw6Var2.M = v02;
            yw6Var2.setDividerColor(l8c.ch);
            yw6Var = yw6Var2;
        }
        return new vp9(yw6Var);
    }
}
