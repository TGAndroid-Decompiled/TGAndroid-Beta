package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class rka extends FragmentContextView {
    public final yma X0;

    public rka(yma ymaVar, Context context, e eVar, yma ymaVar2, trb trbVar) {
        super(context, eVar, ymaVar2, false, trbVar);
        this.X0 = ymaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        yma ymaVar = this.X0;
        jk3 jk3Var = ymaVar.S0;
        FrameLayout frameLayout = ymaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        jk3Var.j(frameLayout, z, true);
    }
}
