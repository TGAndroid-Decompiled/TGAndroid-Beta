package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class m33 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        hka hkaVar = (hka) view;
        hkaVar.w = (TLRPC.TL_help_country) yrcVar.H;
        hkaVar.f();
        hkaVar.setDivider(z);
        hkaVar.c(yrcVar.e, false);
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.K(yrcVar2);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        hka hkaVar = new hka(context, z6cVar);
        hkaVar.setBackground(null);
        return hkaVar;
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.L(yrcVar2);
    }
}
