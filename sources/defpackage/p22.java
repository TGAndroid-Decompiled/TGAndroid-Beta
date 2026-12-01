package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class p22 extends FragmentContextView {
    public final FrameLayout X0;
    public final t22 Y0;

    public p22(t22 t22Var, Context context, e eVar, FrameLayout frameLayout, atb atbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, atbVar);
        this.Y0 = t22Var;
        this.X0 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        bl3 bl3Var = this.Y0.O;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        bl3Var.j(this.X0, z, true);
    }
}
