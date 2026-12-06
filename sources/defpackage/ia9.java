package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class ia9 extends ie9 {
    public final int c;
    public final Context d;
    public final nvb e;
    public final boolean f;
    public final pa9 h;

    public ia9(pa9 pa9Var, int i, Context context, nvb nvbVar, boolean z) {
        this.h = pa9Var;
        this.c = i;
        this.d = context;
        this.e = nvbVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        pa9 pa9Var = this.h;
        int size = pa9Var.n.size();
        if (!pa9Var.I.isEmpty() && !qh7.s1(this.c).N3()) {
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
    public final void t(ef9 ef9Var, int i) {
        if (ef9Var.f == 0) {
            ((fa9) ef9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout fa9Var;
        if (i != 0) {
            pa9 pa9Var = this.h;
            f87 f87Var = pa9Var.K;
            if (f87Var != null) {
                if (f87Var.getParent() != null) {
                    ((ViewGroup) pa9Var.K.getParent()).removeView(pa9Var.K);
                }
            } else {
                pa9Var.e();
            }
            Context context = this.d;
            fa9Var = new FrameLayout(context);
            View view = new View(context);
            qwb.i(view, qwb.K(0.06f, svb.E8), this.e);
            fa9Var.addView(view, n0f.c(8.0f, -1));
            fa9Var.addView(pa9Var.K, n0f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            fa9Var = new fa9(0, this.c, this.e, this.d, true, this.f);
        }
        return new ef9(fa9Var);
    }
}
