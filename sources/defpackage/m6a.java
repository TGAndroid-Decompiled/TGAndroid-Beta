package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class m6a extends t59 {
    public final n6a M;

    public m6a(int i, f73 f73Var, n6a n6aVar, Context context) {
        super(1, i, f73Var, context, false, true);
        this.M = n6aVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        lfb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, i9b.a(this.M.d.r));
    }
}
