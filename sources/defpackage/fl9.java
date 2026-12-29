package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class fl9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final ule d;
    public final po9 e;

    public fl9(e eVar, Context context, ule uleVar, po9 po9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = uleVar;
        this.e = po9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        po9 po9Var = this.e;
        ule uleVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                v41.b0(eVar).c(nm.S2(fj6.M0(2131754480, null), -1, 2, new rh1(context, (byte) 11), uleVar)).j();
                nm.h3(po9Var);
                return;
            case 1:
                v41.b0(eVar).c(nm.S2(fj6.M0(2131754480, null), -1, 2, new rh1(context, (byte) 9), uleVar)).j();
                nm.h3(po9Var);
                return;
            default:
                v41.b0(eVar).c(nm.S2(fj6.M0(2131754480, null), -1, 2, new rh1(context, (byte) 14), uleVar)).j();
                nm.h3(po9Var);
                return;
        }
    }
}
