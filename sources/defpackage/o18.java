package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class o18 implements Runnable {
    public final byte a = 1;
    public final sv7 b;
    public final ov7[] c;

    public o18(sv7 sv7Var, ov7[] ov7VarArr) {
        this.b = sv7Var;
        this.c = ov7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ov7[] ov7VarArr = this.c;
        sv7 sv7Var = this.b;
        switch (b) {
            case 0:
                ov7 ov7Var = ov7VarArr[0];
                if (ov7Var != null) {
                    sv7Var.n(ov7Var, 1);
                    ov7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(sv7Var, ov7VarArr);
                return;
        }
    }

    public o18(ov7[] ov7VarArr, sv7 sv7Var) {
        this.c = ov7VarArr;
        this.b = sv7Var;
    }
}
