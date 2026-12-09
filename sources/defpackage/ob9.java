package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class ob9 extends mf9 {
    public final int c;
    public final Context d;
    public final iwb e;
    public final boolean f;
    public final vb9 h;

    public ob9(vb9 vb9Var, int i, Context context, iwb iwbVar, boolean z) {
        this.h = vb9Var;
        this.c = i;
        this.d = context;
        this.e = iwbVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        vb9 vb9Var = this.h;
        int size = vb9Var.n.size();
        if (!vb9Var.I.isEmpty() && !xi7.s1(this.c).N3()) {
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
    public final void t(ig9 ig9Var, int i) {
        if (ig9Var.f == 0) {
            ((kb9) ig9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout kb9Var;
        if (i != 0) {
            vb9 vb9Var = this.h;
            j97 j97Var = vb9Var.K;
            if (j97Var != null) {
                if (j97Var.getParent() != null) {
                    ((ViewGroup) vb9Var.K.getParent()).removeView(vb9Var.K);
                }
            } else {
                vb9Var.e();
            }
            Context context = this.d;
            kb9Var = new FrameLayout(context);
            View view = new View(context);
            lxb.i(view, lxb.K(0.06f, nwb.E8), this.e);
            kb9Var.addView(view, k1f.c(8.0f, -1));
            kb9Var.addView(vb9Var.K, k1f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            kb9Var = new kb9(0, this.c, this.e, this.d, true, this.f);
        }
        return new ig9(kb9Var);
    }
}
