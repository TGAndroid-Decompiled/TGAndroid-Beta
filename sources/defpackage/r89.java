package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class r89 extends sc9 {
    public final int c;
    public final Context d;
    public final stb e;
    public final boolean f;
    public final y89 h;

    public r89(y89 y89Var, int i, Context context, stb stbVar, boolean z) {
        this.h = y89Var;
        this.c = i;
        this.d = context;
        this.e = stbVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        y89 y89Var = this.h;
        int size = y89Var.n.size();
        if (!y89Var.I.isEmpty() && !zg7.s1(this.c).L3()) {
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
    public final void t(pd9 pd9Var, int i) {
        if (pd9Var.f == 0) {
            ((n89) pd9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout n89Var;
        if (i != 0) {
            y89 y89Var = this.h;
            o77 o77Var = y89Var.K;
            if (o77Var != null) {
                if (o77Var.getParent() != null) {
                    ((ViewGroup) y89Var.K.getParent()).removeView(y89Var.K);
                }
            } else {
                y89Var.e();
            }
            Context context = this.d;
            n89Var = new FrameLayout(context);
            View view = new View(context);
            vub.i(view, vub.K(0.06f, xtb.E8), this.e);
            n89Var.addView(view, tye.c(8.0f, -1));
            n89Var.addView(y89Var.K, tye.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            n89Var = new n89(0, this.c, this.e, this.d, true, this.f);
        }
        return new pd9(n89Var);
    }
}
