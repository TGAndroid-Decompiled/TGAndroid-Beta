package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ma1 extends FragmentContextView {
    public final byte X0 = 1;
    public final e Y0;

    public ma1(s9c s9cVar, Context context, s9c s9cVar2) {
        super(context, s9cVar2, null, false, null);
        this.Y0 = s9cVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                wa1 wa1Var = (wa1) eVar;
                qm3 qm3Var = wa1Var.I;
                FrameLayout frameLayout = wa1Var.J;
                if (i == 0) {
                    z = true;
                }
                qm3Var.j(frameLayout, z, true);
                return;
            default:
                s9c s9cVar = (s9c) eVar;
                qm3 qm3Var2 = s9cVar.V0;
                FrameLayout frameLayout2 = s9cVar.G0;
                if (i == 0) {
                    z = true;
                }
                qm3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public ma1(wa1 wa1Var, Context context, wa1 wa1Var2, ka1 ka1Var, rxb rxbVar) {
        super(context, wa1Var2, ka1Var, false, rxbVar);
        this.Y0 = wa1Var;
    }
}
