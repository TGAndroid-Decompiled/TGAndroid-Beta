package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class p8a extends u79 {
    public final q8a M;

    public p8a(int i, d73 d73Var, q8a q8aVar, Context context) {
        super(1, i, d73Var, context, false, true);
        this.M = q8aVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        nhb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, lbb.a(this.M.d.r));
    }
}
