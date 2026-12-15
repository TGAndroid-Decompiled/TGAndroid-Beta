package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class q18 implements Runnable {
    public final byte a = 1;
    public final uv7 b;
    public final qv7[] c;

    public q18(uv7 uv7Var, qv7[] qv7VarArr) {
        this.b = uv7Var;
        this.c = qv7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qv7[] qv7VarArr = this.c;
        uv7 uv7Var = this.b;
        switch (b) {
            case 0:
                qv7 qv7Var = qv7VarArr[0];
                if (qv7Var != null) {
                    uv7Var.n(qv7Var, 1);
                    qv7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(uv7Var, qv7VarArr);
                return;
        }
    }

    public q18(qv7[] qv7VarArr, uv7 uv7Var) {
        this.c = qv7VarArr;
        this.b = uv7Var;
    }
}
