package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class eqa extends FragmentContextView {
    public final nsa X0;

    public eqa(nsa nsaVar, Context context, e eVar, nsa nsaVar2, rxb rxbVar) {
        super(context, eVar, nsaVar2, false, rxbVar);
        this.X0 = nsaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        nsa nsaVar = this.X0;
        qm3 qm3Var = nsaVar.S0;
        FrameLayout frameLayout = nsaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        qm3Var.j(frameLayout, z, true);
    }
}
