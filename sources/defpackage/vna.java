package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class vna extends FragmentContextView {
    public final bqa X0;

    public vna(bqa bqaVar, Context context, e eVar, bqa bqaVar2, hvb hvbVar) {
        super(context, eVar, bqaVar2, false, hvbVar);
        this.X0 = bqaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        bqa bqaVar = this.X0;
        ul3 ul3Var = bqaVar.S0;
        FrameLayout frameLayout = bqaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        ul3Var.j(frameLayout, z, true);
    }
}
