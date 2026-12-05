package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class hz7 implements Runnable {
    public final byte a = 1;
    public final rt7 b;
    public final nt7[] c;

    public hz7(rt7 rt7Var, nt7[] nt7VarArr) {
        this.b = rt7Var;
        this.c = nt7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nt7[] nt7VarArr = this.c;
        rt7 rt7Var = this.b;
        switch (b) {
            case 0:
                nt7 nt7Var = nt7VarArr[0];
                if (nt7Var != null) {
                    rt7Var.n(nt7Var, 1);
                    nt7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(rt7Var, nt7VarArr);
                return;
        }
    }

    public hz7(nt7[] nt7VarArr, rt7 rt7Var) {
        this.c = nt7VarArr;
        this.b = rt7Var;
    }
}
