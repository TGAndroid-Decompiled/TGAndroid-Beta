package defpackage;
public final class c48 implements Runnable {
    public final byte a;
    public final y48 b;
    public final nx9 c;

    public c48(y48 y48Var, nx9 nx9Var, byte b) {
        this.a = b;
        this.b = y48Var;
        this.c = nx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nx9 nx9Var = this.c;
        y48 y48Var = this.b;
        switch (b) {
            case 0:
                y48Var.x0(nx9Var, true);
                return;
            default:
                y48Var.v0(nx9Var);
                return;
        }
    }
}
