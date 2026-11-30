package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class f6a extends m59 {
    public final g6a M;

    public f6a(int i, g63 g63Var, g6a g6aVar, Context context) {
        super(1, i, g63Var, context, false, true);
        this.M = g6aVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        cfb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, a9b.a(this.M.d.r));
    }
}
