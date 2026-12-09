package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class ej5 extends gf9 {
    public final Context c;
    public final p3a d;
    public cj5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final fj5 x;

    public ej5(fj5 fj5Var, Context context) {
        this.x = fj5Var;
        this.c = context;
        p3a p3aVar = new p3a(true);
        this.d = p3aVar;
        p3aVar.a = new dj5(this);
    }

    @Override
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof jp6) {
            ((jp6) view).a();
        }
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        View view = ig9Var.a;
        if ((!(view instanceof jp6) || !this.x.V1.contains(Long.valueOf(((jp6) view).getUserId()))) && ig9Var.f == 0) {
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
        p3a p3aVar = this.d;
        int size = p3aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = p3aVar.e.size();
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
    public final void t(defpackage.ig9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej5.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        jp6 jp6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    jp6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new uf9(-1, bm.M(56.0f)));
                    jp6Var = view;
                }
            } else {
                ?? bb5Var = new bb5(context, null);
                lxb.h(nwb.Yg, null, bb5Var);
                bb5Var.setTextColor(nwb.Fh);
                jp6Var = bb5Var;
            }
        } else {
            jp6 jp6Var2 = new jp6(this.c, 2, 2, false, null);
            jp6Var2.setCustomRightImage(2131232202);
            jp6Var2.setNameColor(nwb.x0(null, nwb.ch, false));
            int x0 = nwb.x0(null, nwb.ah, false);
            int x02 = nwb.x0(null, nwb.eh, false);
            jp6Var2.P = true;
            jp6Var2.I = x0;
            jp6Var2.J = x02;
            jp6Var2.setDividerColor(nwb.ih);
            jp6Var = jp6Var2;
        }
        return new ig9(jp6Var);
    }
}
