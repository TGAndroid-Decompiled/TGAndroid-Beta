package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class c32 extends FragmentContextView {
    public final FrameLayout a1;
    public final g32 b1;

    public c32(g32 g32Var, Context context, e eVar, FrameLayout frameLayout, ule uleVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, uleVar);
        this.b1 = g32Var;
        this.a1 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        dn3 dn3Var = this.b1.R;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        dn3Var.j(this.a1, z, true);
    }
}
