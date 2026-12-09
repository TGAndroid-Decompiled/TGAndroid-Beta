package defpackage;

import android.content.Context;
public final class und implements Runnable {
    public final byte a;
    public final qod b;

    public und(qod qodVar, byte b) {
        this.a = b;
        this.b = qodVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qod qodVar = this.b;
        switch (b) {
            case 0:
                yxa yxaVar = qodVar.e;
                d27 d27Var = (d27) yxaVar.c;
                if (d27Var == null) {
                    d27Var = d27.d((Context) yxaVar.b);
                    yxaVar.c = d27Var;
                }
                d27Var.h(qodVar);
                return;
            default:
                qodVar.n();
                return;
        }
    }
}
