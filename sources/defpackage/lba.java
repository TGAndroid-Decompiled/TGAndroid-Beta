package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class lba extends bb9 {
    public final mba M;

    public lba(int i, e83 e83Var, mba mbaVar, Context context) {
        super(1, i, e83Var, context, false, true);
        this.M = mbaVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        ukb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, ueb.a(this.M.d.r));
    }
}
