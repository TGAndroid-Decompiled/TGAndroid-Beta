package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class o92 extends aeb {
    public final byte S = 2;
    public final View T;

    public o92(kic kicVar) {
        super(null, false);
        this.T = kicVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                p92 p92Var = (p92) view;
                p92Var.I.getOrCreateStoryViewer().H(p92Var.getContext(), j, new se1(this, (byte) 21));
                return;
            case 1:
                ((w99) view).b(j);
                return;
            default:
                kic kicVar = (kic) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(kicVar.getContext(), j, udb.a((td9) kicVar.getParent()));
                    return;
                }
                return;
        }
    }

    public o92(w99 w99Var, hvb hvbVar) {
        super(hvbVar, false);
        this.T = w99Var;
    }

    public o92(p92 p92Var) {
        super(null, true);
        this.T = p92Var;
    }
}
