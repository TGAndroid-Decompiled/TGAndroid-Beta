package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class n08 implements Runnable {
    public final byte a = 1;
    public final ru7 b;
    public final nu7[] c;

    public n08(ru7 ru7Var, nu7[] nu7VarArr) {
        this.b = ru7Var;
        this.c = nu7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nu7[] nu7VarArr = this.c;
        ru7 ru7Var = this.b;
        switch (b) {
            case 0:
                nu7 nu7Var = nu7VarArr[0];
                if (nu7Var != null) {
                    ru7Var.n(nu7Var, 1);
                    nu7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(ru7Var, nu7VarArr);
                return;
        }
    }

    public n08(nu7[] nu7VarArr, ru7 ru7Var) {
        this.c = nu7VarArr;
        this.b = ru7Var;
    }
}
