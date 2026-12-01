package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class ix7 implements Runnable {
    public final byte a = 1;
    public final or7 b;
    public final kr7[] c;

    public ix7(or7 or7Var, kr7[] kr7VarArr) {
        this.b = or7Var;
        this.c = kr7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kr7[] kr7VarArr = this.c;
        or7 or7Var = this.b;
        switch (b) {
            case 0:
                kr7 kr7Var = kr7VarArr[0];
                if (kr7Var != null) {
                    or7Var.n(kr7Var, 1);
                    kr7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(or7Var, kr7VarArr);
                return;
        }
    }

    public ix7(kr7[] kr7VarArr, or7 or7Var) {
        this.c = kr7VarArr;
        this.b = or7Var;
    }
}
