package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class r38 implements Runnable {
    public final byte a = 1;
    public final ex7 b;
    public final ax7[] c;

    public r38(ex7 ex7Var, ax7[] ax7VarArr) {
        this.b = ex7Var;
        this.c = ax7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ax7[] ax7VarArr = this.c;
        ex7 ex7Var = this.b;
        switch (b) {
            case 0:
                ax7 ax7Var = ax7VarArr[0];
                if (ax7Var != null) {
                    ex7Var.n(ax7Var, 1);
                    ax7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(ex7Var, ax7VarArr);
                return;
        }
    }

    public r38(ax7[] ax7VarArr, ex7 ex7Var) {
        this.c = ax7VarArr;
        this.b = ex7Var;
    }
}
