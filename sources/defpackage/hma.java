package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hma extends zk9 {
    public final ima P;

    public hma(int i, cb3 cb3Var, ima imaVar, Context context) {
        super(1, i, cb3Var, context, false, true);
        this.P = imaVar;
    }

    @Override
    public final void b(long j) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        lwb createOverlayStoryViewer = R.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, cqb.a(this.P.d.r));
    }
}
