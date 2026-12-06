package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class h32 extends FragmentContextView {
    public final FrameLayout X0;
    public final l32 Y0;

    public h32(l32 l32Var, Context context, e eVar, FrameLayout frameLayout, nvb nvbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, nvbVar);
        this.Y0 = l32Var;
        this.X0 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        am3 am3Var = this.Y0.O;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        am3Var.j(this.X0, z, true);
    }
}
