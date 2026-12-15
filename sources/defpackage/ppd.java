package defpackage;

import android.content.Context;
public final class ppd implements Runnable {
    public final byte a;
    public final lqd b;

    public ppd(lqd lqdVar, byte b) {
        this.a = b;
        this.b = lqdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lqd lqdVar = this.b;
        switch (b) {
            case 0:
                eza ezaVar = lqdVar.e;
                o27 o27Var = (o27) ezaVar.c;
                if (o27Var == null) {
                    o27Var = o27.d((Context) ezaVar.b);
                    ezaVar.c = o27Var;
                }
                o27Var.h(lqdVar);
                return;
            default:
                lqdVar.n();
                return;
        }
    }
}
