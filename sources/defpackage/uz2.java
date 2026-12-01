package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class uz2 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        q7a q7aVar = (q7a) view;
        q7aVar.w = (TLRPC.TL_help_country) fdcVar.H;
        q7aVar.f();
        q7aVar.setDivider(z);
        q7aVar.c(fdcVar.e, false);
    }

    @Override
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.J(fdcVar2);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        q7a q7aVar = new q7a(context, ysbVar);
        q7aVar.setBackground(null);
        return q7aVar;
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.K(fdcVar2);
    }
}
