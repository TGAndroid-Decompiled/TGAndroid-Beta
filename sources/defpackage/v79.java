package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class v79 extends yb9 {
    public final int c;
    public final Context d;
    public final vsb e;
    public final boolean f;
    public final c89 h;

    public v79(c89 c89Var, int i, Context context, vsb vsbVar, boolean z) {
        this.h = c89Var;
        this.c = i;
        this.d = context;
        this.e = vsbVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        c89 c89Var = this.h;
        int size = c89Var.n.size();
        if (!c89Var.I.isEmpty() && !fg7.s1(this.c).M3()) {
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
    public final void t(vc9 vc9Var, int i) {
        if (vc9Var.f == 0) {
            ((r79) vc9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        FrameLayout r79Var;
        if (i != 0) {
            c89 c89Var = this.h;
            u67 u67Var = c89Var.K;
            if (u67Var != null) {
                if (u67Var.getParent() != null) {
                    ((ViewGroup) c89Var.K.getParent()).removeView(c89Var.K);
                }
            } else {
                c89Var.e();
            }
            Context context = this.d;
            r79Var = new FrameLayout(context);
            View view = new View(context);
            xtb.i(view, xtb.K(0.06f, zsb.E8), this.e);
            r79Var.addView(view, rxe.c(8.0f, -1));
            r79Var.addView(c89Var.K, rxe.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            r79Var = new r79(0, this.c, this.e, this.d, true, this.f);
        }
        return new vc9(r79Var);
    }
}
