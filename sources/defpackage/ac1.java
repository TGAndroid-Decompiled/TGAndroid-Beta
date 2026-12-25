package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ac1 extends FragmentContextView {
    public final byte a1 = 1;
    public final e b1;

    public ac1(gjc gjcVar, Context context, gjc gjcVar2) {
        super(context, gjcVar2, null, false, null);
        this.b1 = gjcVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        e eVar = this.b1;
        switch (b) {
            case 0:
                kc1 kc1Var = (kc1) eVar;
                hq3 hq3Var = kc1Var.L;
                FrameLayout frameLayout = kc1Var.M;
                if (i == 0) {
                    z = true;
                }
                hq3Var.j(frameLayout, z, true);
                return;
            default:
                gjc gjcVar = (gjc) eVar;
                hq3 hq3Var2 = gjcVar.Y0;
                FrameLayout frameLayout2 = gjcVar.J0;
                if (i == 0) {
                    z = true;
                }
                hq3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public ac1(kc1 kc1Var, Context context, kc1 kc1Var2, yb1 yb1Var, z6c z6cVar) {
        super(context, kc1Var2, yb1Var, false, z6cVar);
        this.b1 = kc1Var;
    }
}
