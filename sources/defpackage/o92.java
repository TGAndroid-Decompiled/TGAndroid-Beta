package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class o92 extends jcb {
    public final byte S = 1;
    public final View T;

    public o92(ugc ugcVar) {
        super(null, false);
        this.T = ugcVar;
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
                ((m89) view).b(j);
                return;
            default:
                ugc ugcVar = (ugc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(ugcVar.getContext(), j, ecb.a((lc9) ugcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public o92(m89 m89Var, rtb rtbVar) {
        super(rtbVar, false);
        this.T = m89Var;
    }

    public o92(p92 p92Var) {
        super(null, true);
        this.T = p92Var;
    }
}
