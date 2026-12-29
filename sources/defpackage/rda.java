package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rda extends ld9 {
    public final sda P;

    public rda(int i, y73 y73Var, sda sdaVar, Context context) {
        super(1, i, y73Var, context, false, true);
        this.P = sdaVar;
    }

    @Override
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        lmb createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, fgb.a(this.P.d.r));
    }
}
