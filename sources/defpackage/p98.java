package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class p98 implements Runnable {
    public final byte a = 1;
    public final e38 b;
    public final a38[] c;

    public p98(e38 e38Var, a38[] a38VarArr) {
        this.b = e38Var;
        this.c = a38VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a38[] a38VarArr = this.c;
        e38 e38Var = this.b;
        switch (b) {
            case 0:
                a38 a38Var = a38VarArr[0];
                if (a38Var != null) {
                    e38Var.n(a38Var, 1);
                    a38VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(e38Var, a38VarArr);
                return;
        }
    }

    public p98(a38[] a38VarArr, e38 e38Var) {
        this.c = a38VarArr;
        this.b = e38Var;
    }
}
