package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q7a extends d89 {
    public final st P;

    public q7a(int i, st stVar, j63 j63Var, Context context) {
        super(1, i, j63Var, context, false, true);
        this.P = stVar;
    }

    @Override
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        efb createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, b9b.a(((u7a) this.P.e).r));
    }
}
