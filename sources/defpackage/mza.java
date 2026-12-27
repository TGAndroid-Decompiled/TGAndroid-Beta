package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class mza extends FragmentContextView {
    public final s1b a1;

    public mza(s1b s1bVar, Context context, e eVar, s1b s1bVar2, krd krdVar) {
        super(context, eVar, s1bVar2, false, krdVar);
        this.a1 = s1bVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        s1b s1bVar = this.a1;
        cq3 cq3Var = s1bVar.G0;
        FrameLayout frameLayout = s1bVar.H0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        cq3Var.j(frameLayout, z, true);
    }
}
