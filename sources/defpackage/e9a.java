package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class e9a extends m89 {
    public final f9a M;

    public e9a(int i, w73 w73Var, f9a f9aVar, Context context) {
        super(1, i, w73Var, context, false, true);
        this.M = f9aVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        gib createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, ecb.a(this.M.d.r));
    }
}
