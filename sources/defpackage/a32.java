package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class a32 extends FragmentContextView {
    public final FrameLayout X0;
    public final e32 Y0;

    public a32(e32 e32Var, Context context, e eVar, FrameLayout frameLayout, k0c k0cVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, k0cVar);
        this.Y0 = e32Var;
        this.X0 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        rm3 rm3Var = this.Y0.O;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        rm3Var.j(this.X0, z, true);
    }
}
