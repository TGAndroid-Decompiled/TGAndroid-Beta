package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class ex7 implements Runnable {
    public final byte a = 1;
    public final kr7 b;
    public final gr7[] c;

    public ex7(kr7 kr7Var, gr7[] gr7VarArr) {
        this.b = kr7Var;
        this.c = gr7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gr7[] gr7VarArr = this.c;
        kr7 kr7Var = this.b;
        switch (b) {
            case 0:
                gr7 gr7Var = gr7VarArr[0];
                if (gr7Var != null) {
                    kr7Var.n(gr7Var, 1);
                    gr7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(kr7Var, gr7VarArr);
                return;
        }
    }

    public ex7(gr7[] gr7VarArr, kr7 kr7Var) {
        this.c = gr7VarArr;
        this.b = kr7Var;
    }
}
