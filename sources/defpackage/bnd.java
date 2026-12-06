package defpackage;

import android.content.Context;
public final class bnd implements Runnable {
    public final byte a;
    public final xnd b;

    public bnd(xnd xndVar, byte b) {
        this.a = b;
        this.b = xndVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xnd xndVar = this.b;
        switch (b) {
            case 0:
                cxa cxaVar = xndVar.e;
                z07 z07Var = (z07) cxaVar.c;
                if (z07Var == null) {
                    z07Var = z07.d((Context) cxaVar.b);
                    cxaVar.c = z07Var;
                }
                z07Var.h(xndVar);
                return;
            default:
                xndVar.n();
                return;
        }
    }
}
