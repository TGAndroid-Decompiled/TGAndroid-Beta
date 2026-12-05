package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class maa extends w99 {
    public final naa M;

    public maa(int i, w73 w73Var, naa naaVar, Context context) {
        super(1, i, w73Var, context, false, true);
        this.M = naaVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        ujb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, udb.a(this.M.d.r));
    }
}
