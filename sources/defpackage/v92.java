package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v92 extends ogb {
    public final byte S = 2;
    public final View T;

    public v92(alc alcVar) {
        super(null, false);
        this.T = alcVar;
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
                ((fc9) view).b(j);
                return;
            default:
                alc alcVar = (alc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(alcVar.getContext(), j, jgb.a((dg9) alcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public v92(fc9 fc9Var, yxb yxbVar) {
        super(yxbVar, false);
        this.T = fc9Var;
    }

    public v92(w92 w92Var) {
        super(null, true);
        this.T = w92Var;
    }
}
