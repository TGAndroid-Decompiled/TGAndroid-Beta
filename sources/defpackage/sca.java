package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class sca extends fc9 {
    public final tca M;

    public sca(int i, s83 s83Var, tca tcaVar, Context context) {
        super(1, i, s83Var, context, false, true);
        this.M = tcaVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        nmb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, jgb.a(this.M.d.r));
    }
}
