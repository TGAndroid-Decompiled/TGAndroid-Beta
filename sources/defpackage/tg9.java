package defpackage;
public final class tg9 implements Runnable {
    public final byte a;
    public final fi9 b;

    public tg9(fi9 fi9Var, byte b) {
        this.a = b;
        this.b = fi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fi9 fi9Var = this.b;
        switch (b) {
            case 0:
                wh9 wh9Var = fi9Var.e;
                if (wh9Var != null) {
                    wh9Var.s(fi9Var.K);
                    return;
                }
                return;
            case 1:
                fi9Var.e.t(vh9.a);
                return;
            case 2:
                fi9Var.e.t(vh9.b);
                return;
            default:
                fi9Var.e.t(vh9.c);
                return;
        }
    }
}
