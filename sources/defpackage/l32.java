package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class l32 extends FragmentContextView {
    public final FrameLayout X0;
    public final p32 Y0;

    public l32(p32 p32Var, Context context, e eVar, FrameLayout frameLayout, iwb iwbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, iwbVar);
        this.Y0 = p32Var;
        this.X0 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        em3 em3Var = this.Y0.O;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        em3Var.j(this.X0, z, true);
    }
}
