package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_agent;
public final class gd extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        hd hdVar = (hd) view;
        TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) htcVar.H;
        boolean z2 = htcVar.e;
        boolean z3 = true;
        if (htcVar.A != 1) {
            z3 = false;
        }
        hdVar.a(agentprovider, null, false, z2, z3, z);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new hd(i, h8cVar, context);
    }
}
