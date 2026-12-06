package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class u05 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        haa haaVar = (haa) view;
        haaVar.setUser((TLRPC.User) yfcVar.H);
        haaVar.c(yfcVar.e, false);
        haaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        haa haaVar = new haa(context, false, true, nvbVar, false);
        haaVar.setCellBackgroundVisible(false);
        return haaVar;
    }
}
