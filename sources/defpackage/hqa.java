package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class hqa extends FragmentContextView {
    public final qsa X0;

    public hqa(qsa qsaVar, Context context, e eVar, qsa qsaVar2, yxb yxbVar) {
        super(context, eVar, qsaVar2, false, yxbVar);
        this.X0 = qsaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        qsa qsaVar = this.X0;
        rm3 rm3Var = qsaVar.S0;
        FrameLayout frameLayout = qsaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        rm3Var.j(frameLayout, z, true);
    }
}
