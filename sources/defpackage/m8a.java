package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class m8a extends r79 {
    public final n8a M;

    public m8a(int i, d73 d73Var, n8a n8aVar, Context context) {
        super(1, i, d73Var, context, false, true);
        this.M = n8aVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        khb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, ibb.a(this.M.d.r));
    }
}
