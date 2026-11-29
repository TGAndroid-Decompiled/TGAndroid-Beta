package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d92 extends n9b {
    public final byte S = 0;
    public final View T;

    public d92(xdc xdcVar) {
        super(null, false);
        this.T = xdcVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                e92 e92Var = (e92) view;
                e92Var.I.getOrCreateStoryViewer().H(e92Var.getContext(), j, new yc1(this, (byte) 23));
                return;
            case 1:
                ((t59) view).b(j);
                return;
            default:
                xdc xdcVar = (xdc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(xdcVar.getContext(), j, i9b.a((u99) xdcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public d92(t59 t59Var, wqb wqbVar) {
        super(wqbVar, false);
        this.T = t59Var;
    }

    public d92(e92 e92Var) {
        super(null, true);
        this.T = e92Var;
    }
}
