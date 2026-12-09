package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ja1 extends FragmentContextView {
    public final byte X0 = 1;
    public final e Y0;

    public ja1(f8c f8cVar, Context context, f8c f8cVar2) {
        super(context, f8cVar2, null, false, null);
        this.Y0 = f8cVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                ta1 ta1Var = (ta1) eVar;
                em3 em3Var = ta1Var.I;
                FrameLayout frameLayout = ta1Var.J;
                if (i == 0) {
                    z = true;
                }
                em3Var.j(frameLayout, z, true);
                return;
            default:
                f8c f8cVar = (f8c) eVar;
                em3 em3Var2 = f8cVar.V0;
                FrameLayout frameLayout2 = f8cVar.G0;
                if (i == 0) {
                    z = true;
                }
                em3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public ja1(ta1 ta1Var, Context context, ta1 ta1Var2, ha1 ha1Var, iwb iwbVar) {
        super(context, ta1Var2, ha1Var, false, iwbVar);
        this.Y0 = ta1Var;
    }
}
