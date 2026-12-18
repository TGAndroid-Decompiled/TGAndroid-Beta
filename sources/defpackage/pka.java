package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class pka extends ej9 {
    public final qka P;

    public pka(int i, y93 y93Var, qka qkaVar, Context context) {
        super(1, i, y93Var, context, false, true);
        this.P = qkaVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        kub createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, dob.a(this.P.d.r));
    }
}
