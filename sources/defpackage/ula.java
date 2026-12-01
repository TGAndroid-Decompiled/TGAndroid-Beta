package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ula extends FragmentContextView {
    public final coa X0;

    public ula(coa coaVar, Context context, e eVar, coa coaVar2, vsb vsbVar) {
        super(context, eVar, coaVar2, false, vsbVar);
        this.X0 = coaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        coa coaVar = this.X0;
        bl3 bl3Var = coaVar.S0;
        FrameLayout frameLayout = coaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        bl3Var.j(frameLayout, z, true);
    }
}
