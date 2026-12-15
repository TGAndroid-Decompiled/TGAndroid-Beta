package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vca extends ic9 {
    public final wca M;

    public vca(int i, s83 s83Var, wca wcaVar, Context context) {
        super(1, i, s83Var, context, false, true);
        this.M = wcaVar;
    }

    @Override
    public final void b(long j) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        smb createOverlayStoryViewer = Q.createOverlayStoryViewer();
        createOverlayStoryViewer.getClass();
        createOverlayStoryViewer.H(getContext(), j, mgb.a(this.M.d.r));
    }
}
