package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v92 extends lgb {
    public final byte S = 1;
    public final View T;

    public v92(tkc tkcVar) {
        super(null, false);
        this.T = tkcVar;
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
                ((cc9) view).b(j);
                return;
            default:
                tkc tkcVar = (tkc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(tkcVar.getContext(), j, ggb.a((ag9) tkcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public v92(cc9 cc9Var, rxb rxbVar) {
        super(rxbVar, false);
        this.T = cc9Var;
    }

    public v92(w92 w92Var) {
        super(null, true);
        this.T = w92Var;
    }
}
