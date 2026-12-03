package defpackage;

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class ta5 extends UndoView {
    public final dd5 k0;

    public ta5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = dd5Var;
    }

    @Override
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
