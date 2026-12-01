package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b92 extends qbb {
    public final byte S = 0;
    public final View T;

    public b92(yfc yfcVar) {
        super(null, false);
        this.T = yfcVar;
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
                ((u79) view).b(j);
                return;
            default:
                yfc yfcVar = (yfc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(yfcVar.getContext(), j, lbb.a((tb9) yfcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public b92(u79 u79Var, ysb ysbVar) {
        super(ysbVar, false);
        this.T = u79Var;
    }

    public b92(c92 c92Var) {
        super(null, true);
        this.T = c92Var;
    }
}
