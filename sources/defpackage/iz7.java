package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class iz7 implements Runnable {
    public final byte a = 1;
    public final ws7 b;
    public final ss7[] c;

    public iz7(ws7 ws7Var, ss7[] ss7VarArr) {
        this.b = ws7Var;
        this.c = ss7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ss7[] ss7VarArr = this.c;
        ws7 ws7Var = this.b;
        switch (b) {
            case 0:
                ss7 ss7Var = ss7VarArr[0];
                if (ss7Var != null) {
                    ws7Var.n(ss7Var, 1);
                    ss7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(ws7Var, ss7VarArr);
                return;
        }
    }

    public iz7(ss7[] ss7VarArr, ws7 ws7Var) {
        this.c = ss7VarArr;
        this.b = ws7Var;
    }
}
