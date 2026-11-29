package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class u22 extends FragmentContextView {
    public final FrameLayout X0;
    public final y22 Y0;

    public u22(y22 y22Var, Context context, e eVar, FrameLayout frameLayout, wqb wqbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, wqbVar);
        this.Y0 = y22Var;
        this.X0 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        el3 el3Var = this.Y0.y;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        el3Var.j(this.X0, z, true);
    }
}
