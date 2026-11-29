package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class aa1 extends FragmentContextView {
    public final byte X0 = 0;
    public final e Y0;

    public aa1(u2c u2cVar, Context context, u2c u2cVar2) {
        super(context, u2cVar2, null, false, null);
        this.Y0 = u2cVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                ka1 ka1Var = (ka1) eVar;
                el3 el3Var = ka1Var.I;
                FrameLayout frameLayout = ka1Var.J;
                if (i == 0) {
                    z = true;
                }
                el3Var.j(frameLayout, z, true);
                return;
            default:
                u2c u2cVar = (u2c) eVar;
                el3 el3Var2 = u2cVar.V0;
                FrameLayout frameLayout2 = u2cVar.G0;
                if (i == 0) {
                    z = true;
                }
                el3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public aa1(ka1 ka1Var, Context context, ka1 ka1Var2, y91 y91Var, wqb wqbVar) {
        super(context, ka1Var2, y91Var, false, wqbVar);
        this.Y0 = ka1Var;
    }
}
