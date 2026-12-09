package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class t08 implements Runnable {
    public final byte a = 1;
    public final dv7 b;
    public final zu7[] c;

    public t08(dv7 dv7Var, zu7[] zu7VarArr) {
        this.b = dv7Var;
        this.c = zu7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zu7[] zu7VarArr = this.c;
        dv7 dv7Var = this.b;
        switch (b) {
            case 0:
                zu7 zu7Var = zu7VarArr[0];
                if (zu7Var != null) {
                    dv7Var.n(zu7Var, 1);
                    zu7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(dv7Var, zu7VarArr);
                return;
        }
    }

    public t08(zu7[] zu7VarArr, dv7 dv7Var) {
        this.c = zu7VarArr;
        this.b = dv7Var;
    }
}
