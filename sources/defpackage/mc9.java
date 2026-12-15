package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class mc9 extends lg9 {
    public final int c;
    public final Context d;
    public final cyb e;
    public final boolean f;
    public final tc9 h;

    public mc9(tc9 tc9Var, int i, Context context, cyb cybVar, boolean z) {
        this.h = tc9Var;
        this.c = i;
        this.d = context;
        this.e = cybVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        tc9 tc9Var = this.h;
        int size = tc9Var.n.size();
        if (!tc9Var.I.isEmpty() && !oj7.s1(this.c).N3()) {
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
    public final void t(hh9 hh9Var, int i) {
        if (hh9Var.f == 0) {
            ((ic9) hh9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        FrameLayout ic9Var;
        if (i != 0) {
            tc9 tc9Var = this.h;
            y97 y97Var = tc9Var.K;
            if (y97Var != null) {
                if (y97Var.getParent() != null) {
                    ((ViewGroup) tc9Var.K.getParent()).removeView(tc9Var.K);
                }
            } else {
                tc9Var.e();
            }
            Context context = this.d;
            ic9Var = new FrameLayout(context);
            View view = new View(context);
            izb.i(view, izb.K(0.06f, gyb.y8), this.e);
            ic9Var.addView(view, l3f.c(8.0f, -1));
            ic9Var.addView(tc9Var.K, l3f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            ic9Var = new ic9(0, this.c, this.e, this.d, true, this.f);
        }
        return new hh9(ic9Var);
    }
}
