package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class rs9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final krd d;
    public final wy9 e;

    public rs9(e eVar, Context context, krd krdVar, wy9 wy9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = krdVar;
        this.e = wy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wy9 wy9Var = this.e;
        krd krdVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                x51.b0(eVar).c(an.S2(qo6.M0(2131754480, null), -1, 2, new cj1(context, (byte) 11), krdVar)).j();
                an.h3(wy9Var);
                return;
            case 1:
                x51.b0(eVar).c(an.S2(qo6.M0(2131754480, null), -1, 2, new cj1(context, (byte) 9), krdVar)).j();
                an.h3(wy9Var);
                return;
            default:
                x51.b0(eVar).c(an.S2(qo6.M0(2131754480, null), -1, 2, new cj1(context, (byte) 14), krdVar)).j();
                an.h3(wy9Var);
                return;
        }
    }
}
