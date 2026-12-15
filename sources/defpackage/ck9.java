package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class ck9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final rxb d;
    public final ty9 e;

    public ck9(e eVar, Context context, rxb rxbVar, ty9 ty9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = rxbVar;
        this.e = ty9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ty9 ty9Var = this.e;
        rxb rxbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                m41.b0(eVar).c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 11), rxbVar)).j();
                bm.f3(ty9Var);
                return;
            case 1:
                m41.b0(eVar).c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 9), rxbVar)).j();
                bm.f3(ty9Var);
                return;
            default:
                m41.b0(eVar).c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 14), rxbVar)).j();
                bm.f3(ty9Var);
                return;
        }
    }
}
