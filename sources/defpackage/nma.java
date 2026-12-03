package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class nma extends FragmentContextView {
    public final uoa X0;

    public nma(uoa uoaVar, Context context, e eVar, uoa uoaVar2, stb stbVar) {
        super(context, eVar, uoaVar2, false, stbVar);
        this.X0 = uoaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        uoa uoaVar = this.X0;
        vl3 vl3Var = uoaVar.S0;
        FrameLayout frameLayout = uoaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        vl3Var.j(frameLayout, z, true);
    }
}
