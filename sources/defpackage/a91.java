package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class a91 extends FragmentContextView {
    public final byte X0 = 0;
    public final e Y0;

    public a91(r3c r3cVar, Context context, r3c r3cVar2) {
        super(context, r3cVar2, null, false, null);
        this.Y0 = r3cVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                k91 k91Var = (k91) eVar;
                jk3 jk3Var = k91Var.I;
                FrameLayout frameLayout = k91Var.J;
                if (i == 0) {
                    z = true;
                }
                jk3Var.j(frameLayout, z, true);
                return;
            default:
                r3c r3cVar = (r3c) eVar;
                jk3 jk3Var2 = r3cVar.V0;
                FrameLayout frameLayout2 = r3cVar.G0;
                if (i == 0) {
                    z = true;
                }
                jk3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public a91(k91 k91Var, Context context, k91 k91Var2, y81 y81Var, trb trbVar) {
        super(context, k91Var2, y81Var, false, trbVar);
        this.Y0 = k91Var;
    }
}
