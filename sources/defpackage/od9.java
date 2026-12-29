package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class od9 extends gh9 {
    public final int c;
    public final Context d;
    public final ule e;
    public final boolean f;
    public final vd9 h;

    public od9(vd9 vd9Var, int i, Context context, ule uleVar, boolean z) {
        this.h = vd9Var;
        this.c = i;
        this.d = context;
        this.e = uleVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        vd9 vd9Var = this.h;
        int size = vd9Var.n.size();
        if (!vd9Var.L.isEmpty() && !mk7.w1(this.c).R3()) {
            i = 1;
        } else {
            i = 0;
        }
        return size + i;
    }

    @Override
    public final int d(int i) {
        if (i < this.h.n.size()) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        if (ci9Var.f == 0) {
            ((ld9) ci9Var.a).setUserReaction((cic) this.h.n.get(i));
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        FrameLayout ld9Var;
        if (i != 0) {
            vd9 vd9Var = this.h;
            za7 za7Var = vd9Var.N;
            if (za7Var != null) {
                if (za7Var.getParent() != null) {
                    ((ViewGroup) vd9Var.N.getParent()).removeView(vd9Var.N);
                }
            } else {
                vd9Var.e();
            }
            Context context = this.d;
            ld9Var = new FrameLayout(context);
            View view = new View(context);
            ane.i(view, ane.K(0.06f, yle.y8), this.e);
            ld9Var.addView(view, euh.c(8.0f, -1));
            ld9Var.addView(vd9Var.N, euh.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            ld9Var = new ld9(0, this.c, this.e, this.d, true, this.f);
        }
        return new ci9(ld9Var);
    }
}
