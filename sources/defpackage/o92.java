package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class o92 extends kcb {
    public final byte S = 1;
    public final View T;

    public o92(vgc vgcVar) {
        super(null, false);
        this.T = vgcVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                p92 p92Var = (p92) view;
                p92Var.I.getOrCreateStoryViewer().H(p92Var.getContext(), j, new re1(this, (byte) 21));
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

    public o92(n89 n89Var, stb stbVar) {
        super(stbVar, false);
        this.T = n89Var;
    }

    public o92(p92 p92Var) {
        super(null, true);
        this.T = p92Var;
    }
}
