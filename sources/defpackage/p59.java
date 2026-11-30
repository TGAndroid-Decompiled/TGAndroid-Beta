package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class p59 extends r99 {
    public final int c;
    public final Context d;
    public final kqb e;
    public final boolean f;
    public final w59 h;

    public p59(w59 w59Var, int i, Context context, kqb kqbVar, boolean z) {
        this.h = w59Var;
        this.c = i;
        this.d = context;
        this.e = kqbVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        w59 w59Var = this.h;
        int size = w59Var.n.size();
        if (!w59Var.I.isEmpty() && !ce7.s1(this.c).M3()) {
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
    public final void t(na9 na9Var, int i) {
        if (na9Var.f == 0) {
            ((m59) na9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout m59Var;
        if (i != 0) {
            w59 w59Var = this.h;
            u47 u47Var = w59Var.K;
            if (u47Var != null) {
                if (u47Var.getParent() != null) {
                    ((ViewGroup) w59Var.K.getParent()).removeView(w59Var.K);
                }
            } else {
                w59Var.e();
            }
            Context context = this.d;
            m59Var = new FrameLayout(context);
            View view = new View(context);
            nrb.i(view, nrb.K(0.06f, pqb.E8), this.e);
            m59Var.addView(view, que.c(8.0f, -1));
            m59Var.addView(w59Var.K, que.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            m59Var = new m59(0, this.c, this.e, this.d, true, this.f);
        }
        return new na9(m59Var);
    }
}
