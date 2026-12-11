package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class voa extends FragmentContextView {
    public final era X0;

    public voa(era eraVar, Context context, e eVar, era eraVar2, ewb ewbVar) {
        super(context, eVar, eraVar2, false, ewbVar);
        this.X0 = eraVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        era eraVar = this.X0;
        dm3 dm3Var = eraVar.S0;
        FrameLayout frameLayout = eraVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        dm3Var.j(frameLayout, z, true);
    }
}
