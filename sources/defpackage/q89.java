package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class q89 extends rc9 {
    public final int c;
    public final Context d;
    public final rtb e;
    public final boolean f;
    public final x89 h;

    public q89(x89 x89Var, int i, Context context, rtb rtbVar, boolean z) {
        this.h = x89Var;
        this.c = i;
        this.d = context;
        this.e = rtbVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        x89 x89Var = this.h;
        int size = x89Var.n.size();
        if (!x89Var.I.isEmpty() && !yg7.s1(this.c).L3()) {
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
    public final void t(od9 od9Var, int i) {
        if (od9Var.f == 0) {
            ((m89) od9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout m89Var;
        if (i != 0) {
            x89 x89Var = this.h;
            n77 n77Var = x89Var.K;
            if (n77Var != null) {
                if (n77Var.getParent() != null) {
                    ((ViewGroup) x89Var.K.getParent()).removeView(x89Var.K);
                }
            } else {
                x89Var.e();
            }
            Context context = this.d;
            m89Var = new FrameLayout(context);
            View view = new View(context);
            uub.i(view, uub.K(0.06f, wtb.E8), this.e);
            m89Var.addView(view, sye.c(8.0f, -1));
            m89Var.addView(x89Var.K, sye.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            m89Var = new m89(0, this.c, this.e, this.d, true, this.f);
        }
        return new od9(m89Var);
    }
}
