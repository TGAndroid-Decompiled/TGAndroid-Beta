package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class gc9 extends fg9 {
    public final int c;
    public final Context d;
    public final rxb e;
    public final boolean f;
    public final nc9 h;

    public gc9(nc9 nc9Var, int i, Context context, rxb rxbVar, boolean z) {
        this.h = nc9Var;
        this.c = i;
        this.d = context;
        this.e = rxbVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        nc9 nc9Var = this.h;
        int size = nc9Var.n.size();
        if (!nc9Var.I.isEmpty() && !ij7.s1(this.c).N3()) {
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
    public final void t(bh9 bh9Var, int i) {
        if (bh9Var.f == 0) {
            ((cc9) bh9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout cc9Var;
        if (i != 0) {
            nc9 nc9Var = this.h;
            s97 s97Var = nc9Var.K;
            if (s97Var != null) {
                if (s97Var.getParent() != null) {
                    ((ViewGroup) nc9Var.K.getParent()).removeView(nc9Var.K);
                }
            } else {
                nc9Var.e();
            }
            Context context = this.d;
            cc9Var = new FrameLayout(context);
            View view = new View(context);
            xyb.i(view, xyb.K(0.06f, vxb.y8), this.e);
            cc9Var.addView(view, x2f.c(8.0f, -1));
            cc9Var.addView(nc9Var.K, x2f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            cc9Var = new cc9(0, this.c, this.e, this.d, true, this.f);
        }
        return new bh9(cc9Var);
    }
}
