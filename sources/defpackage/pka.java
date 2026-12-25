package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class pka extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        qka qkaVar = (qka) view;
        qkaVar.setUser((TLRPC.User) yrcVar.H);
        qkaVar.c(yrcVar.e, false);
        qkaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new qka(context, true, false, z6cVar, false);
    }
}
