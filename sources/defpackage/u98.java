package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class u98 implements Runnable {
    public final byte a = 1;
    public final j38 b;
    public final f38[] c;

    public u98(j38 j38Var, f38[] f38VarArr) {
        this.b = j38Var;
        this.c = f38VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f38[] f38VarArr = this.c;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                f38 f38Var = f38VarArr[0];
                if (f38Var != null) {
                    j38Var.n(f38Var, 1);
                    f38VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(j38Var, f38VarArr);
                return;
        }
    }

    public u98(f38[] f38VarArr, j38 j38Var) {
        this.c = f38VarArr;
        this.b = j38Var;
    }
}
