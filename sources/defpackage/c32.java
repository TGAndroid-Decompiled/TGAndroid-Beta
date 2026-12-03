package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class c32 extends FragmentContextView {
    public final FrameLayout X0;
    public final g32 Y0;

    public c32(g32 g32Var, Context context, e eVar, FrameLayout frameLayout, rtb rtbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, rtbVar);
        this.Y0 = g32Var;
        this.X0 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        ul3 ul3Var = this.Y0.O;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        ul3Var.j(this.X0, z, true);
    }
}
