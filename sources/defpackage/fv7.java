package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class fv7 implements Runnable {
    public final byte a = 1;
    public final op7 b;
    public final kp7[] c;

    public fv7(op7 op7Var, kp7[] kp7VarArr) {
        this.b = op7Var;
        this.c = kp7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kp7[] kp7VarArr = this.c;
        op7 op7Var = this.b;
        switch (b) {
            case 0:
                kp7 kp7Var = kp7VarArr[0];
                if (kp7Var != null) {
                    op7Var.n(kp7Var, 1);
                    kp7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(op7Var, kp7VarArr);
                return;
        }
    }

    public fv7(kp7[] kp7VarArr, op7 op7Var) {
        this.c = kp7VarArr;
        this.b = op7Var;
    }
}
