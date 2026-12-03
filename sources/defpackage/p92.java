package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class p92 extends lcb {
    public final byte S = 1;
    public final View T;

    public p92(vgc vgcVar) {
        super(null, false);
        this.T = vgcVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                q92 q92Var = (q92) view;
                q92Var.I.getOrCreateStoryViewer().H(q92Var.getContext(), j, new se1(this, (byte) 21));
                return;
            case 1:
                ((n89) view).b(j);
                return;
            default:
                vgc vgcVar = (vgc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(vgcVar.getContext(), j, fcb.a((mc9) vgcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public p92(n89 n89Var, stb stbVar) {
        super(stbVar, false);
        this.T = n89Var;
    }

    public p92(q92 q92Var) {
        super(null, true);
        this.T = q92Var;
    }
}
