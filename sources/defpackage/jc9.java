package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class jc9 extends ig9 {
    public final int c;
    public final Context d;
    public final yxb e;
    public final boolean f;
    public final qc9 h;

    public jc9(qc9 qc9Var, int i, Context context, yxb yxbVar, boolean z) {
        this.h = qc9Var;
        this.c = i;
        this.d = context;
        this.e = yxbVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        qc9 qc9Var = this.h;
        int size = qc9Var.n.size();
        if (!qc9Var.I.isEmpty() && !lj7.s1(this.c).N3()) {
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
    public final void t(eh9 eh9Var, int i) {
        if (eh9Var.f == 0) {
            ((fc9) eh9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout fc9Var;
        if (i != 0) {
            qc9 qc9Var = this.h;
            v97 v97Var = qc9Var.K;
            if (v97Var != null) {
                if (v97Var.getParent() != null) {
                    ((ViewGroup) qc9Var.K.getParent()).removeView(qc9Var.K);
                }
            } else {
                qc9Var.e();
            }
            Context context = this.d;
            fc9Var = new FrameLayout(context);
            View view = new View(context);
            ezb.i(view, ezb.K(0.06f, cyb.y8), this.e);
            fc9Var.addView(view, h3f.c(8.0f, -1));
            fc9Var.addView(qc9Var.K, h3f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            fc9Var = new fc9(0, this.c, this.e, this.d, true, this.f);
        }
        return new eh9(fc9Var);
    }
}
