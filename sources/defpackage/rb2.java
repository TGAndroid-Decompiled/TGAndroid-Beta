package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rb2 extends aqb {
    public final byte S = 2;
    public final View T;

    public rb2(jfe jfeVar) {
        super(null, false);
        this.T = jfeVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                sb2 sb2Var = (sb2) view;
                sb2Var.L.getOrCreateStoryViewer().H(sb2Var.getContext(), j, new ue1(this, (byte) 23));
                return;
            case 1:
                ((tk9) view).b(j);
                return;
            default:
                jfe jfeVar = (jfe) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(jfeVar.getContext(), j, vpb.a((oo9) jfeVar.getParent()));
                    return;
                }
                return;
        }
    }

    public rb2(tk9 tk9Var, krd krdVar) {
        super(krdVar, false);
        this.T = tk9Var;
    }

    public rb2(sb2 sb2Var) {
        super(null, true);
        this.T = sb2Var;
    }
}
