package defpackage;

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class fj5 extends UndoView {
    public final pl5 n0;

    public fj5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = pl5Var;
    }

    @Override
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.n0.s2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
