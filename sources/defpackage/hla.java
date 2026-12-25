package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hla extends yj9 {
    public final ila P;

    public hla(int i, ab3 ab3Var, ila ilaVar, Context context) {
        super(1, i, ab3Var, context, false, true);
        this.P = ilaVar;
    }

    @Override
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        nvb createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, cpb.a(this.P.d.r));
    }
}
