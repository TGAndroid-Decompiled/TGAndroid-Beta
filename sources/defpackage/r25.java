package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class r25 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        fca fcaVar = (fca) view;
        fcaVar.setUser((TLRPC.User) kicVar.H);
        fcaVar.c(kicVar.e, false);
        fcaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        fca fcaVar = new fca(context, false, true, cybVar, false);
        fcaVar.setCellBackgroundVisible(false);
        return fcaVar;
    }
}
