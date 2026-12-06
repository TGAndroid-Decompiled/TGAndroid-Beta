package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ea1 extends FragmentContextView {
    public final byte X0 = 1;
    public final e Y0;

    public ea1(l7c l7cVar, Context context, l7c l7cVar2) {
        super(context, l7cVar2, null, false, null);
        this.Y0 = l7cVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                oa1 oa1Var = (oa1) eVar;
                am3 am3Var = oa1Var.I;
                FrameLayout frameLayout = oa1Var.J;
                if (i == 0) {
                    z = true;
                }
                am3Var.j(frameLayout, z, true);
                return;
            default:
                l7c l7cVar = (l7c) eVar;
                am3 am3Var2 = l7cVar.V0;
                FrameLayout frameLayout2 = l7cVar.G0;
                if (i == 0) {
                    z = true;
                }
                am3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public ea1(oa1 oa1Var, Context context, oa1 oa1Var2, ca1 ca1Var, nvb nvbVar) {
        super(context, oa1Var2, ca1Var, false, nvbVar);
        this.Y0 = oa1Var;
    }
}
