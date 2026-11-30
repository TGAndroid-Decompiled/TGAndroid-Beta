package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class lja extends FragmentContextView {
    public final sla X0;

    public lja(sla slaVar, Context context, e eVar, sla slaVar2, kqb kqbVar) {
        super(context, eVar, slaVar2, false, kqbVar);
        this.X0 = slaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        sla slaVar = this.X0;
        gk3 gk3Var = slaVar.S0;
        FrameLayout frameLayout = slaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        gk3Var.j(frameLayout, z, true);
    }
}
