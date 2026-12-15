package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class kqa extends FragmentContextView {
    public final tsa X0;

    public kqa(tsa tsaVar, Context context, e eVar, tsa tsaVar2, cyb cybVar) {
        super(context, eVar, tsaVar2, false, cybVar);
        this.X0 = tsaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        tsa tsaVar = this.X0;
        rm3 rm3Var = tsaVar.S0;
        FrameLayout frameLayout = tsaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        rm3Var.j(frameLayout, z, true);
    }
}
