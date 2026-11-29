package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class sja extends FragmentContextView {
    public final zla X0;

    public sja(zla zlaVar, Context context, e eVar, zla zlaVar2, wqb wqbVar) {
        super(context, eVar, zlaVar2, false, wqbVar);
        this.X0 = zlaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        zla zlaVar = this.X0;
        el3 el3Var = zlaVar.S0;
        FrameLayout frameLayout = zlaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        el3Var.j(frameLayout, z, true);
    }
}
