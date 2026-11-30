package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class v69 extends xa9 {
    public final int c;
    public final Context d;
    public final trb e;
    public final boolean f;
    public final c79 h;

    public v69(c79 c79Var, int i, Context context, trb trbVar, boolean z) {
        this.h = c79Var;
        this.c = i;
        this.d = context;
        this.e = trbVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        c79 c79Var = this.h;
        int size = c79Var.n.size();
        if (!c79Var.I.isEmpty() && !ef7.s1(this.c).M3()) {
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
    public final void t(ub9 ub9Var, int i) {
        if (ub9Var.f == 0) {
            ((s69) ub9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout s69Var;
        if (i != 0) {
            c79 c79Var = this.h;
            w57 w57Var = c79Var.K;
            if (w57Var != null) {
                if (w57Var.getParent() != null) {
                    ((ViewGroup) c79Var.K.getParent()).removeView(c79Var.K);
                }
            } else {
                c79Var.e();
            }
            Context context = this.d;
            s69Var = new FrameLayout(context);
            View view = new View(context);
            vsb.i(view, vsb.K(0.06f, xrb.E8), this.e);
            s69Var.addView(view, rwe.c(8.0f, -1));
            s69Var.addView(c79Var.K, rwe.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            s69Var = new s69(0, this.c, this.e, this.d, true, this.f);
        }
        return new ub9(s69Var);
    }
}
