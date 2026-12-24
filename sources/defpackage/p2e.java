package defpackage;

import android.content.Context;
public final class p2e implements Runnable {
    public final byte a;
    public final l3e b;

    public p2e(l3e l3eVar, byte b) {
        this.a = b;
        this.b = l3eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l3e l3eVar = this.b;
        switch (b) {
            case 0:
                e6b e6bVar = l3eVar.e;
                v97 v97Var = (v97) e6bVar.c;
                if (v97Var == null) {
                    v97Var = v97.d((Context) e6bVar.b);
                    e6bVar.c = v97Var;
                }
                v97Var.h(l3eVar);
                return;
            default:
                l3eVar.n();
                return;
        }
    }
}
