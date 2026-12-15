package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class gk9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final ayb d;
    public final uy9 e;

    public gk9(e eVar, Context context, ayb aybVar, uy9 uy9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = aybVar;
        this.e = uy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uy9 uy9Var = this.e;
        ayb aybVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                m41.b0(eVar).c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 11), aybVar)).j();
                bm.f3(uy9Var);
                return;
            case 1:
                m41.b0(eVar).c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 9), aybVar)).j();
                bm.f3(uy9Var);
                return;
            default:
                m41.b0(eVar).c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 14), aybVar)).j();
                bm.f3(uy9Var);
                return;
        }
    }
}
