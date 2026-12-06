package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class t92 extends jeb {
    public final byte S = 1;
    public final View T;

    public t92(ric ricVar) {
        super(null, false);
        this.T = ricVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                u92 u92Var = (u92) view;
                u92Var.I.getOrCreateStoryViewer().H(u92Var.getContext(), j, new gf1(this, (byte) 20));
                return;
            case 1:
                ((fa9) view).b(j);
                return;
            default:
                ric ricVar = (ric) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(ricVar.getContext(), j, deb.a((ce9) ricVar.getParent()));
                    return;
                }
                return;
        }
    }

    public t92(fa9 fa9Var, nvb nvbVar) {
        super(nvbVar, false);
        this.T = fa9Var;
    }

    public t92(u92 u92Var) {
        super(null, true);
        this.T = u92Var;
    }
}
