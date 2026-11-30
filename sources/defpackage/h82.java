package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class h82 extends mab {
    public final byte S = 0;
    public final View T;

    public h82(tec tecVar) {
        super(null, false);
        this.T = tecVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                i82 i82Var = (i82) view;
                i82Var.I.getOrCreateStoryViewer().H(i82Var.getContext(), j, new ce1(this, (byte) 20));
                return;
            case 1:
                ((s69) view).b(j);
                return;
            default:
                tec tecVar = (tec) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(tecVar.getContext(), j, hab.a((ra9) tecVar.getParent()));
                    return;
                }
                return;
        }
    }

    public h82(s69 s69Var, trb trbVar) {
        super(trbVar, false);
        this.T = s69Var;
    }

    public h82(i82 i82Var) {
        super(null, true);
        this.T = i82Var;
    }
}
