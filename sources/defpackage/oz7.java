package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class oz7 implements Runnable {
    public final byte a = 1;
    public final yt7 b;
    public final ut7[] c;

    public oz7(yt7 yt7Var, ut7[] ut7VarArr) {
        this.b = yt7Var;
        this.c = ut7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ut7[] ut7VarArr = this.c;
        yt7 yt7Var = this.b;
        switch (b) {
            case 0:
                ut7 ut7Var = ut7VarArr[0];
                if (ut7Var != null) {
                    yt7Var.n(ut7Var, 1);
                    ut7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(yt7Var, ut7VarArr);
                return;
        }
    }

    public oz7(ut7[] ut7VarArr, yt7 yt7Var) {
        this.c = ut7VarArr;
        this.b = yt7Var;
    }
}
