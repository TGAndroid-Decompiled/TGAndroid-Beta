package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class lma extends FragmentContextView {
    public final toa X0;

    public lma(toa toaVar, Context context, e eVar, toa toaVar2, rtb rtbVar) {
        super(context, eVar, toaVar2, false, rtbVar);
        this.X0 = toaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        toa toaVar = this.X0;
        ul3 ul3Var = toaVar.S0;
        FrameLayout frameLayout = toaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        ul3Var.j(frameLayout, z, true);
    }
}
