package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_agent;
public final class gd extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        hd hdVar = (hd) view;
        TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) lceVar.H;
        boolean z2 = lceVar.e;
        boolean z3 = true;
        if (lceVar.A != 1) {
            z3 = false;
        }
        hdVar.a(agentprovider, null, false, z2, z3, z);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new hd(i, krdVar, context);
    }
}
