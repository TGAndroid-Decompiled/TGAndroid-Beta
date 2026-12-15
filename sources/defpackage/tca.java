package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class tca extends gc9 {
    public final uca M;

    public tca(int i, s83 s83Var, uca ucaVar, Context context) {
        super(1, i, s83Var, context, false, true);
        this.M = ucaVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        qmb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, kgb.a(this.M.d.r));
    }
}
