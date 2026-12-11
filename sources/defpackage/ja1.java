package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ja1 extends FragmentContextView {
    public final byte X0 = 0;
    public final e Y0;

    public ja1(z7c z7cVar, Context context, z7c z7cVar2) {
        super(context, z7cVar2, null, false, null);
        this.Y0 = z7cVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                ta1 ta1Var = (ta1) eVar;
                dm3 dm3Var = ta1Var.I;
                FrameLayout frameLayout = ta1Var.J;
                if (i == 0) {
                    z = true;
                }
                dm3Var.j(frameLayout, z, true);
                return;
            default:
                z7c z7cVar = (z7c) eVar;
                dm3 dm3Var2 = z7cVar.V0;
                FrameLayout frameLayout2 = z7cVar.G0;
                if (i == 0) {
                    z = true;
                }
                dm3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public ja1(ta1 ta1Var, Context context, ta1 ta1Var2, ha1 ha1Var, ewb ewbVar) {
        super(context, ta1Var2, ha1Var, false, ewbVar);
        this.Y0 = ta1Var;
    }
}
