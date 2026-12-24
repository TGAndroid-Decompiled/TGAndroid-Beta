package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class u92 extends lib {
    public final byte S = 1;
    public final View T;

    public u92(wnc wncVar) {
        super(null, false);
        this.T = wncVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                v92 v92Var = (v92) view;
                v92Var.I.getOrCreateStoryViewer().H(v92Var.getContext(), j, new bf1(this, (byte) 21));
                return;
            case 1:
                ((ee9) view).b(j);
                return;
            default:
                wnc wncVar = (wnc) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(wncVar.getContext(), j, gib.a((bi9) wncVar.getParent()));
                    return;
                }
                return;
        }
    }

    public u92(ee9 ee9Var, k0c k0cVar) {
        super(k0cVar, false);
        this.T = ee9Var;
    }

    public u92(v92 v92Var) {
        super(null, true);
        this.T = v92Var;
    }
}
