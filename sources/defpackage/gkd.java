package defpackage;

import android.content.Context;
public final class gkd implements Runnable {
    public final byte a;
    public final cld b;

    public gkd(cld cldVar, byte b) {
        this.a = b;
        this.b = cldVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cld cldVar = this.b;
        switch (b) {
            case 0:
                whb whbVar = cldVar.e;
                pz6 pz6Var = (pz6) whbVar.c;
                if (pz6Var == null) {
                    pz6Var = pz6.d((Context) whbVar.b);
                    whbVar.c = pz6Var;
                }
                pz6Var.h(cldVar);
                return;
            default:
                cldVar.n();
                return;
        }
    }
}
