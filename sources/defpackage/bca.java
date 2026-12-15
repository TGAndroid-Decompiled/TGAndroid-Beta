package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class bca extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        cca ccaVar = (cca) view;
        ccaVar.setUser((TLRPC.User) gicVar.H);
        ccaVar.c(gicVar.e, false);
        ccaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new cca(context, true, false, yxbVar, false);
    }
}
