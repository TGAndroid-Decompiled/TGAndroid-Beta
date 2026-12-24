package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class esa extends FragmentContextView {
    public final kua X0;

    public esa(kua kuaVar, Context context, e eVar, kua kuaVar2, k0c k0cVar) {
        super(context, eVar, kuaVar2, false, k0cVar);
        this.X0 = kuaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        kua kuaVar = this.X0;
        rm3 rm3Var = kuaVar.D0;
        FrameLayout frameLayout = kuaVar.E0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        rm3Var.j(frameLayout, z, true);
    }
}
