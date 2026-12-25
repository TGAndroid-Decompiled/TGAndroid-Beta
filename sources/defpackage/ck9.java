package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class ck9 extends zn9 {
    public final int c;
    public final Context d;
    public final z6c e;
    public final boolean f;
    public final jk9 h;

    public ck9(jk9 jk9Var, int i, Context context, z6c z6cVar, boolean z) {
        this.h = jk9Var;
        this.c = i;
        this.d = context;
        this.e = z6cVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        jk9 jk9Var = this.h;
        int size = jk9Var.n.size();
        if (!jk9Var.L.isEmpty() && !cq7.w1(this.c).S3()) {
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
    public final void t(vo9 vo9Var, int i) {
        if (vo9Var.f == 0) {
            ((yj9) vo9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout yj9Var;
        if (i != 0) {
            jk9 jk9Var = this.h;
            mg7 mg7Var = jk9Var.N;
            if (mg7Var != null) {
                if (mg7Var.getParent() != null) {
                    ((ViewGroup) jk9Var.N.getParent()).removeView(jk9Var.N);
                }
            } else {
                jk9Var.e();
            }
            Context context = this.d;
            yj9Var = new FrameLayout(context);
            View view = new View(context);
            f8c.i(view, f8c.K(0.06f, d7c.y8), this.e);
            yj9Var.addView(view, eff.c(8.0f, -1));
            yj9Var.addView(jk9Var.N, eff.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            yj9Var = new yj9(0, this.c, this.e, this.d, true, this.f);
        }
        return new vo9(yj9Var);
    }
}
