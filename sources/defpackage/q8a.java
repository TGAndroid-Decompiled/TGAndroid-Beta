package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q8a extends v79 {
    public final r8a M;

    public q8a(int i, d73 d73Var, r8a r8aVar, Context context) {
        super(1, i, d73Var, context, false, true);
        this.M = r8aVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        ohb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, mbb.a(this.M.d.r));
    }
}
