package defpackage;

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class oj5 extends UndoView {
    public final yl5 n0;

    public oj5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = yl5Var;
    }

    @Override
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.n0.s2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
