package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class g82 extends f9b {
    public final byte S = 0;
    public final View T;

    public g82(mdc mdcVar) {
        super(null, false);
        this.T = mdcVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                h82 h82Var = (h82) view;
                h82Var.I.getOrCreateStoryViewer().H(h82Var.getContext(), j, new td1(this, (byte) 21));
                return;
            case 1:
                ((m59) view).b(j);
                return;
            default:
                mdc mdcVar = (mdc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(mdcVar.getContext(), j, a9b.a((l99) mdcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public g82(m59 m59Var, kqb kqbVar) {
        super(kqbVar, false);
        this.T = m59Var;
    }

    public g82(h82 h82Var) {
        super(null, true);
        this.T = h82Var;
    }
}
