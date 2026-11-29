package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_agent;
public final class cd extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        dd ddVar = (dd) view;
        TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) ebcVar.H;
        boolean z2 = ebcVar.e;
        boolean z3 = true;
        if (ebcVar.A != 1) {
            z3 = false;
        }
        ddVar.a(agentprovider, null, false, z2, z3, z);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new dd(i, wqbVar, context);
    }
}
