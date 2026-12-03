package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class d32 extends FragmentContextView {
    public final FrameLayout X0;
    public final h32 Y0;

    public d32(h32 h32Var, Context context, e eVar, FrameLayout frameLayout, stb stbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, stbVar);
        this.Y0 = h32Var;
        this.X0 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        vl3 vl3Var = this.Y0.O;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        vl3Var.j(this.X0, z, true);
    }
}
