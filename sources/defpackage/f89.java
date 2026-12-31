package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class f89 extends vb9 {
    public final int c;
    public final Context d;
    public final wue e;
    public final boolean f;
    public final k89 h;

    public f89(k89 k89Var, int i, Context context, wue wueVar, boolean z) {
        this.h = k89Var;
        this.c = i;
        this.d = context;
        this.e = wueVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        k89 k89Var = this.h;
        int size = k89Var.n.size();
        if (!k89Var.L.isEmpty() && !gg7.w1(this.c).R3()) {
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
    public final void t(rc9 rc9Var, int i) {
        if (rc9Var.f == 0) {
            ((d89) rc9Var.a).setUserReaction((rgc) this.h.n.get(i));
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        FrameLayout d89Var;
        if (i != 0) {
            k89 k89Var = this.h;
            y67 y67Var = k89Var.N;
            if (y67Var != null) {
                if (y67Var.getParent() != null) {
                    ((ViewGroup) k89Var.N.getParent()).removeView(k89Var.N);
                }
            } else {
                k89Var.e();
            }
            Context context = this.d;
            d89Var = new FrameLayout(context);
            View view = new View(context);
            bwe.i(view, bwe.K(0.06f, ave.y8), this.e);
            d89Var.addView(view, g2i.c(8.0f, -1));
            d89Var.addView(k89Var.N, g2i.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            d89Var = new d89(0, this.c, this.e, this.d, true, this.f);
        }
        return new rc9(d89Var);
    }
}
