package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class db1 extends FragmentContextView {
    public final byte a1 = 1;
    public final e b1;

    public db1(lic licVar, Context context, lic licVar2) {
        super(context, licVar2, null, false, null);
        this.b1 = licVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        e eVar = this.b1;
        switch (b) {
            case 0:
                nb1 nb1Var = (nb1) eVar;
                ep3 ep3Var = nb1Var.L;
                FrameLayout frameLayout = nb1Var.M;
                if (i == 0) {
                    z = true;
                }
                ep3Var.j(frameLayout, z, true);
                return;
            default:
                lic licVar = (lic) eVar;
                ep3 ep3Var2 = licVar.Y0;
                FrameLayout frameLayout2 = licVar.J0;
                if (i == 0) {
                    z = true;
                }
                ep3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public db1(nb1 nb1Var, Context context, nb1 nb1Var2, bb1 bb1Var, f6c f6cVar) {
        super(context, nb1Var2, bb1Var, false, f6cVar);
        this.b1 = nb1Var;
    }
}
