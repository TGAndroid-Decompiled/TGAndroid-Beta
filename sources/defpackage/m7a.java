package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class m7a extends s69 {
    public final n7a M;

    public m7a(int i, j63 j63Var, n7a n7aVar, Context context) {
        super(1, i, j63Var, context, false, true);
        this.M = n7aVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        jgb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, hab.a(this.M.d.r));
    }
}
