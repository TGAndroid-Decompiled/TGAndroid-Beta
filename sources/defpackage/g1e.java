package defpackage;

import android.content.Context;
public final class g1e implements Runnable {
    public final byte a;
    public final c2e b;

    public g1e(c2e c2eVar, byte b) {
        this.a = b;
        this.b = c2eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c2e c2eVar = this.b;
        switch (b) {
            case 0:
                f5b f5bVar = c2eVar.e;
                g97 g97Var = (g97) f5bVar.c;
                if (g97Var == null) {
                    g97Var = g97.d((Context) f5bVar.b);
                    f5bVar.c = g97Var;
                }
                g97Var.h(c2eVar);
                return;
            default:
                c2eVar.n();
                return;
        }
    }
}
