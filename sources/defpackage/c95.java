package defpackage;

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class c95 extends UndoView {
    public final lb5 k0;

    public c95(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = lb5Var;
    }

    @Override
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.t2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
