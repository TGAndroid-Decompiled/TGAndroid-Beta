package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b92 extends sbb {
    public final byte S = 2;
    public final View T;

    public b92(agc agcVar) {
        super(null, false);
        this.T = agcVar;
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
                ((v79) view).b(j);
                return;
            default:
                agc agcVar = (agc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(agcVar.getContext(), j, mbb.a((ub9) agcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public b92(v79 v79Var, atb atbVar) {
        super(atbVar, false);
        this.T = v79Var;
    }

    public b92(c92 c92Var) {
        super(null, true);
        this.T = c92Var;
    }
}
