package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ja1 extends FragmentContextView {
    public final byte X0 = 1;
    public final e Y0;

    public ja1(scc sccVar, Context context, scc sccVar2) {
        super(context, sccVar2, null, false, null);
        this.Y0 = sccVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                ta1 ta1Var = (ta1) eVar;
                rm3 rm3Var = ta1Var.I;
                FrameLayout frameLayout = ta1Var.J;
                if (i == 0) {
                    z = true;
                }
                rm3Var.j(frameLayout, z, true);
                return;
            default:
                scc sccVar = (scc) eVar;
                rm3 rm3Var2 = sccVar.V0;
                FrameLayout frameLayout2 = sccVar.G0;
                if (i == 0) {
                    z = true;
                }
                rm3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public ja1(ta1 ta1Var, Context context, ta1 ta1Var2, ha1 ha1Var, k0c k0cVar) {
        super(context, ta1Var2, ha1Var, false, k0cVar);
        this.Y0 = ta1Var;
    }
}
