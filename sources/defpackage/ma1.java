package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ma1 extends FragmentContextView {
    public final byte X0 = 1;
    public final e Y0;

    public ma1(bac bacVar, Context context, bac bacVar2) {
        super(context, bacVar2, null, false, null);
        this.Y0 = bacVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                wa1 wa1Var = (wa1) eVar;
                rm3 rm3Var = wa1Var.I;
                FrameLayout frameLayout = wa1Var.J;
                if (i == 0) {
                    z = true;
                }
                rm3Var.j(frameLayout, z, true);
                return;
            default:
                bac bacVar = (bac) eVar;
                rm3 rm3Var2 = bacVar.V0;
                FrameLayout frameLayout2 = bacVar.G0;
                if (i == 0) {
                    z = true;
                }
                rm3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public ma1(wa1 wa1Var, Context context, wa1 wa1Var2, ka1 ka1Var, ayb aybVar) {
        super(context, wa1Var2, ka1Var, false, aybVar);
        this.Y0 = wa1Var;
    }
}
