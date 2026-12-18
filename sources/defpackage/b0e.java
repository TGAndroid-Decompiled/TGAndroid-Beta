package defpackage;

import android.content.Context;
public final class b0e implements Runnable {
    public final byte a;
    public final x0e b;

    public b0e(x0e x0eVar, byte b) {
        this.a = b;
        this.b = x0eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x0e x0eVar = this.b;
        switch (b) {
            case 0:
                hsa hsaVar = x0eVar.e;
                j87 j87Var = (j87) hsaVar.c;
                if (j87Var == null) {
                    j87Var = j87.d((Context) hsaVar.b);
                    hsaVar.c = j87Var;
                }
                j87Var.h(x0eVar);
                return;
            default:
                x0eVar.n();
                return;
        }
    }
}
