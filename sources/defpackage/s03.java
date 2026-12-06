package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class s03 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        y9a y9aVar = (y9a) view;
        y9aVar.w = (TLRPC.TL_help_country) yfcVar.H;
        y9aVar.f();
        y9aVar.setDivider(z);
        y9aVar.c(yfcVar.e, false);
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.J(yfcVar2);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        y9a y9aVar = new y9a(context, nvbVar);
        y9aVar.setBackground(null);
        return y9aVar;
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.K(yfcVar2);
    }
}
