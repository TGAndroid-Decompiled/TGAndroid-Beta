package defpackage;

import android.content.Context;
public final class hkd implements Runnable {
    public final byte a;
    public final dld b;

    public hkd(dld dldVar, byte b) {
        this.a = b;
        this.b = dldVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dld dldVar = this.b;
        switch (b) {
            case 0:
                xhb xhbVar = dldVar.e;
                oz6 oz6Var = (oz6) xhbVar.c;
                if (oz6Var == null) {
                    oz6Var = oz6.d((Context) xhbVar.b);
                    xhbVar.c = oz6Var;
                }
                oz6Var.h(dldVar);
                return;
            default:
                dldVar.n();
                return;
        }
    }
}
