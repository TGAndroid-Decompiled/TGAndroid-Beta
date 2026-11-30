package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class a91 extends FragmentContextView {
    public final byte X0 = 1;
    public final e Y0;

    public a91(k2c k2cVar, Context context, k2c k2cVar2) {
        super(context, k2cVar2, null, false, null);
        this.Y0 = k2cVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                k91 k91Var = (k91) eVar;
                gk3 gk3Var = k91Var.I;
                FrameLayout frameLayout = k91Var.J;
                if (i == 0) {
                    z = true;
                }
                gk3Var.j(frameLayout, z, true);
                return;
            default:
                k2c k2cVar = (k2c) eVar;
                gk3 gk3Var2 = k2cVar.V0;
                FrameLayout frameLayout2 = k2cVar.G0;
                if (i == 0) {
                    z = true;
                }
                gk3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public a91(k91 k91Var, Context context, k91 k91Var2, y81 y81Var, kqb kqbVar) {
        super(context, k91Var2, y81Var, false, kqbVar);
        this.Y0 = k91Var;
    }
}
