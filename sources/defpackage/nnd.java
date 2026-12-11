package defpackage;

import android.content.Context;
public final class nnd implements Runnable {
    public final byte a;
    public final jod b;

    public nnd(jod jodVar, byte b) {
        this.a = b;
        this.b = jodVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jod jodVar = this.b;
        switch (b) {
            case 0:
                sxa sxaVar = jodVar.e;
                r17 r17Var = (r17) sxaVar.c;
                if (r17Var == null) {
                    r17Var = r17.d((Context) sxaVar.b);
                    sxaVar.c = r17Var;
                }
                r17Var.h(jodVar);
                return;
            default:
                jodVar.n();
                return;
        }
    }
}
