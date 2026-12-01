package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class hx7 implements Runnable {
    public final byte a = 1;
    public final nr7 b;
    public final jr7[] c;

    public hx7(nr7 nr7Var, jr7[] jr7VarArr) {
        this.b = nr7Var;
        this.c = jr7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jr7[] jr7VarArr = this.c;
        nr7 nr7Var = this.b;
        switch (b) {
            case 0:
                jr7 jr7Var = jr7VarArr[0];
                if (jr7Var != null) {
                    nr7Var.n(jr7Var, 1);
                    jr7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(nr7Var, jr7VarArr);
                return;
        }
    }

    public hx7(jr7[] jr7VarArr, nr7 nr7Var) {
        this.c = jr7VarArr;
        this.b = nr7Var;
    }
}
