package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class pca extends cc9 {
    public final qca M;

    public pca(int i, s83 s83Var, qca qcaVar, Context context) {
        super(1, i, s83Var, context, false, true);
        this.M = qcaVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        gmb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, ggb.a(this.M.d.r));
    }
}
