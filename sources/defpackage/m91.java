package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class m91 extends FragmentContextView {
    public final byte X0 = 1;
    public final e Y0;

    public m91(t4c t4cVar, Context context, t4c t4cVar2) {
        super(context, t4cVar2, null, false, null);
        this.Y0 = t4cVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                w91 w91Var = (w91) eVar;
                bl3 bl3Var = w91Var.I;
                FrameLayout frameLayout = w91Var.J;
                if (i == 0) {
                    z = true;
                }
                bl3Var.j(frameLayout, z, true);
                return;
            default:
                t4c t4cVar = (t4c) eVar;
                bl3 bl3Var2 = t4cVar.V0;
                FrameLayout frameLayout2 = t4cVar.G0;
                if (i == 0) {
                    z = true;
                }
                bl3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public m91(w91 w91Var, Context context, w91 w91Var2, k91 k91Var, vsb vsbVar) {
        super(context, w91Var2, k91Var, false, vsbVar);
        this.Y0 = w91Var;
    }
}
