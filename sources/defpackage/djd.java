package defpackage;

import android.content.Context;
public final class djd implements Runnable {
    public final byte a;
    public final zjd b;

    public djd(zjd zjdVar, byte b) {
        this.a = b;
        this.b = zjdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zjd zjdVar = this.b;
        switch (b) {
            case 0:
                gbb gbbVar = zjdVar.e;
                qy6 qy6Var = (qy6) gbbVar.c;
                if (qy6Var == null) {
                    qy6Var = qy6.d((Context) gbbVar.b);
                    gbbVar.c = qy6Var;
                }
                qy6Var.h(zjdVar);
                return;
            default:
                zjdVar.n();
                return;
        }
    }
}
