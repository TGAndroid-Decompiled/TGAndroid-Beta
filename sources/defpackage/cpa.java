package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class cpa extends FragmentContextView {
    public final kra X0;

    public cpa(kra kraVar, Context context, e eVar, kra kraVar2, iwb iwbVar) {
        super(context, eVar, kraVar2, false, iwbVar);
        this.X0 = kraVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        kra kraVar = this.X0;
        em3 em3Var = kraVar.S0;
        FrameLayout frameLayout = kraVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        em3Var.j(frameLayout, z, true);
    }
}
