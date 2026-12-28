package defpackage;
public final class c58 implements Runnable {
    public final byte a;
    public final y58 b;
    public final by9 c;

    public c58(y58 y58Var, by9 by9Var, byte b) {
        this.a = b;
        this.b = y58Var;
        this.c = by9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        by9 by9Var = this.c;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.x0(by9Var, true);
                return;
            default:
                y58Var.v0(by9Var);
                return;
        }
    }
}
