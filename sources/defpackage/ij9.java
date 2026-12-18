package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class ij9 extends gn9 {
    public final int c;
    public final Context d;
    public final f6c e;
    public final boolean f;
    public final pj9 h;

    public ij9(pj9 pj9Var, int i, Context context, f6c f6cVar, boolean z) {
        this.h = pj9Var;
        this.c = i;
        this.d = context;
        this.e = f6cVar;
        this.f = z;
    }

    @Override
    public final int b() {
        int i;
        pj9 pj9Var = this.h;
        int size = pj9Var.n.size();
        if (!pj9Var.L.isEmpty() && !ep7.s1(this.c).N3()) {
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
    public final void t(co9 co9Var, int i) {
        if (co9Var.f == 0) {
            ((ej9) co9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout ej9Var;
        if (i != 0) {
            pj9 pj9Var = this.h;
            of7 of7Var = pj9Var.N;
            if (of7Var != null) {
                if (of7Var.getParent() != null) {
                    ((ViewGroup) pj9Var.N.getParent()).removeView(pj9Var.N);
                }
            } else {
                pj9Var.e();
            }
            Context context = this.d;
            ej9Var = new FrameLayout(context);
            View view = new View(context);
            m7c.i(view, m7c.K(0.06f, j6c.y8), this.e);
            ej9Var.addView(view, zdf.c(8.0f, -1));
            ej9Var.addView(pj9Var.N, zdf.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            ej9Var = new ej9(0, this.c, this.e, this.d, true, this.f);
        }
        return new co9(ej9Var);
    }
}
