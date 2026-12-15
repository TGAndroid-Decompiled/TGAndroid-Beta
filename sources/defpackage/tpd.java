package defpackage;

import android.content.Context;
public final class tpd implements Runnable {
    public final byte a;
    public final pqd b;

    public tpd(pqd pqdVar, byte b) {
        this.a = b;
        this.b = pqdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pqd pqdVar = this.b;
        switch (b) {
            case 0:
                hza hzaVar = pqdVar.e;
                r27 r27Var = (r27) hzaVar.c;
                if (r27Var == null) {
                    r27Var = r27.d((Context) hzaVar.b);
                    hzaVar.c = r27Var;
                }
                r27Var.h(pqdVar);
                return;
            default:
                pqdVar.n();
                return;
        }
    }
}
