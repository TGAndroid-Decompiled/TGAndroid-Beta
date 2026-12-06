package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class hoa extends FragmentContextView {
    public final oqa X0;

    public hoa(oqa oqaVar, Context context, e eVar, oqa oqaVar2, nvb nvbVar) {
        super(context, eVar, oqaVar2, false, nvbVar);
        this.X0 = oqaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        oqa oqaVar = this.X0;
        am3 am3Var = oqaVar.S0;
        FrameLayout frameLayout = oqaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        am3Var.j(frameLayout, z, true);
    }
}
