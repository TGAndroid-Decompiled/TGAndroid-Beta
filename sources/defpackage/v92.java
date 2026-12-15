package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v92 extends pgb {
    public final byte S = 2;
    public final View T;

    public v92(clc clcVar) {
        super(null, false);
        this.T = clcVar;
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
                ((gc9) view).b(j);
                return;
            default:
                clc clcVar = (clc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(clcVar.getContext(), j, kgb.a((eg9) clcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public v92(gc9 gc9Var, ayb aybVar) {
        super(aybVar, false);
        this.T = gc9Var;
    }

    public v92(w92 w92Var) {
        super(null, true);
        this.T = w92Var;
    }
}
