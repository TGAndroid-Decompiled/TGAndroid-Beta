package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class eya extends FragmentContextView {
    public final m0b a1;

    public eya(m0b m0bVar, Context context, e eVar, m0b m0bVar2, f6c f6cVar) {
        super(context, eVar, m0bVar2, false, f6cVar);
        this.a1 = m0bVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        m0b m0bVar = this.a1;
        ep3 ep3Var = m0bVar.G0;
        FrameLayout frameLayout = m0bVar.H0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        ep3Var.j(frameLayout, z, true);
    }
}
