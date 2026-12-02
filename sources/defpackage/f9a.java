package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class f9a extends n89 {
    public final g9a M;

    public f9a(int i, w73 w73Var, g9a g9aVar, Context context) {
        super(1, i, w73Var, context, false, true);
        this.M = g9aVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        hib createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, fcb.a(this.M.d.r));
    }
}
