package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b92 extends obb {
    public final byte S = 0;
    public final View T;

    public b92(vfc vfcVar) {
        super(null, false);
        this.T = vfcVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                c92 c92Var = (c92) view;
                c92Var.I.getOrCreateStoryViewer().H(c92Var.getContext(), j, new fe1(this, (byte) 21));
                return;
            case 1:
                ((r79) view).b(j);
                return;
            default:
                vfc vfcVar = (vfc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(vfcVar.getContext(), j, ibb.a((qb9) vfcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public b92(r79 r79Var, vsb vsbVar) {
        super(vsbVar, false);
        this.T = r79Var;
    }

    public b92(c92 c92Var) {
        super(null, true);
        this.T = c92Var;
    }
}
