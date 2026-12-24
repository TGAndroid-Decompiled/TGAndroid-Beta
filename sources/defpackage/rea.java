package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rea extends ee9 {
    public final sea M;

    public rea(int i, n83 n83Var, sea seaVar, Context context) {
        super(1, i, n83Var, context, false, true);
        this.M = seaVar;
    }

    @Override
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        qob createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, gib.a(this.M.d.r));
    }
}
