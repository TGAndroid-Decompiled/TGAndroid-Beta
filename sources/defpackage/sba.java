package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class sba extends kb9 {
    public final tba M;

    public sba(int i, g83 g83Var, tba tbaVar, Context context) {
        super(1, i, g83Var, context, false, true);
        this.M = tbaVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        zkb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, zeb.a(this.M.d.r));
    }
}
