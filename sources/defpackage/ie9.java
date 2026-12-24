package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class ie9 extends gi9 {
    public final int c;
    public final Context d;
    public final k0c e;
    public final boolean f;
    public final pe9 h;

    public ie9(pe9 pe9Var, int i, Context context, k0c k0cVar, boolean z) {
        this.h = pe9Var;
        this.c = i;
        this.d = context;
        this.e = k0cVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        pe9 pe9Var = this.h;
        int size = pe9Var.n.size();
        if (!pe9Var.I.isEmpty() && !pk7.u1(this.c).P3()) {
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
    public final void t(cj9 cj9Var, int i) {
        if (cj9Var.f == 0) {
            ((ee9) cj9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout ee9Var;
        if (i != 0) {
            pe9 pe9Var = this.h;
            ab7 ab7Var = pe9Var.K;
            if (ab7Var != null) {
                if (ab7Var.getParent() != null) {
                    ((ViewGroup) pe9Var.K.getParent()).removeView(pe9Var.K);
                }
            } else {
                pe9Var.e();
            }
            Context context = this.d;
            ee9Var = new FrameLayout(context);
            View view = new View(context);
            r1c.i(view, r1c.K(0.06f, p0c.y8), this.e);
            ee9Var.addView(view, n6f.c(8.0f, -1));
            ee9Var.addView(pe9Var.K, n6f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            ee9Var = new ee9(0, this.c, this.e, this.d, true, this.f);
        }
        return new cj9(ee9Var);
    }
}
