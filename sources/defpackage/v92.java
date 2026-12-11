package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v92 extends zeb {
    public final byte S = 2;
    public final View T;

    public v92(ajc ajcVar) {
        super(null, false);
        this.T = ajcVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                w92 w92Var = (w92) view;
                w92Var.I.getOrCreateStoryViewer().H(w92Var.getContext(), j, new bf1(this, (byte) 21));
                return;
            case 1:
                ((bb9) view).b(j);
                return;
            default:
                ajc ajcVar = (ajc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(ajcVar.getContext(), j, ueb.a((ye9) ajcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public v92(bb9 bb9Var, ewb ewbVar) {
        super(ewbVar, false);
        this.T = bb9Var;
    }

    public v92(w92 w92Var) {
        super(null, true);
        this.T = w92Var;
    }
}
