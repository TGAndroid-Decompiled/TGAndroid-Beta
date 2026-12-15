package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v92 extends rgb {
    public final byte S = 2;
    public final View T;

    public v92(elc elcVar) {
        super(null, false);
        this.T = elcVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                w92 w92Var = (w92) view;
                w92Var.I.getOrCreateStoryViewer().H(w92Var.getContext(), j, new ff1(this, (byte) 20));
                return;
            case 1:
                ((ic9) view).b(j);
                return;
            default:
                elc elcVar = (elc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(elcVar.getContext(), j, mgb.a((gg9) elcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public v92(ic9 ic9Var, cyb cybVar) {
        super(cybVar, false);
        this.T = ic9Var;
    }

    public v92(w92 w92Var) {
        super(null, true);
        this.T = w92Var;
    }
}
