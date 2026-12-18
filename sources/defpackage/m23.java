package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class m23 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        pja pjaVar = (pja) view;
        pjaVar.w = (TLRPC.TL_help_country) zqcVar.H;
        pjaVar.f();
        pjaVar.setDivider(z);
        pjaVar.c(zqcVar.e, false);
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.K(zqcVar2);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        pja pjaVar = new pja(context, f6cVar);
        pjaVar.setBackground(null);
        return pjaVar;
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.L(zqcVar2);
    }
}
