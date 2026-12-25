package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_agent;
public final class gd extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        hd hdVar = (hd) view;
        TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) yrcVar.H;
        boolean z2 = yrcVar.e;
        boolean z3 = true;
        if (yrcVar.A != 1) {
            z3 = false;
        }
        hdVar.a(agentprovider, null, false, z2, z3, z);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new hd(i, z6cVar, context);
    }
}
