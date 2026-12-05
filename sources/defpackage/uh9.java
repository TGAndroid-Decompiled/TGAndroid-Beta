package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class uh9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final hvb d;
    public final hi9 e;

    public uh9(e eVar, Context context, hvb hvbVar, hi9 hi9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = hvbVar;
        this.e = hi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hi9 hi9Var = this.e;
        hvb hvbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                c41.b0(eVar).c(pl.P2(ag6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 11), hvbVar)).j();
                pl.e3(hi9Var);
                return;
            case 1:
                c41.b0(eVar).c(pl.P2(ag6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 9), hvbVar)).j();
                pl.e3(hi9Var);
                return;
            default:
                c41.b0(eVar).c(pl.P2(ag6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 14), hvbVar)).j();
                pl.e3(hi9Var);
                return;
        }
    }
}
