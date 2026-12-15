package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class k18 implements Runnable {
    public final byte a = 1;
    public final ov7 b;
    public final kv7[] c;

    public k18(ov7 ov7Var, kv7[] kv7VarArr) {
        this.b = ov7Var;
        this.c = kv7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kv7[] kv7VarArr = this.c;
        ov7 ov7Var = this.b;
        switch (b) {
            case 0:
                kv7 kv7Var = kv7VarArr[0];
                if (kv7Var != null) {
                    ov7Var.n(kv7Var, 1);
                    kv7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(ov7Var, kv7VarArr);
                return;
        }
    }

    public k18(kv7[] kv7VarArr, ov7 ov7Var) {
        this.c = kv7VarArr;
        this.b = ov7Var;
    }
}
