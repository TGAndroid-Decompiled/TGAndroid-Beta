package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class iqa extends FragmentContextView {
    public final rsa X0;

    public iqa(rsa rsaVar, Context context, e eVar, rsa rsaVar2, ayb aybVar) {
        super(context, eVar, rsaVar2, false, aybVar);
        this.X0 = rsaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        rsa rsaVar = this.X0;
        rm3 rm3Var = rsaVar.S0;
        FrameLayout frameLayout = rsaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        rm3Var.j(frameLayout, z, true);
    }
}
