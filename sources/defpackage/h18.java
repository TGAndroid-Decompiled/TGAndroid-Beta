package defpackage;
public final class h18 implements Runnable {
    public final byte a;
    public final c28 b;
    public final zu9 c;

    public h18(c28 c28Var, zu9 zu9Var, byte b) {
        this.a = b;
        this.b = c28Var;
        this.c = zu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zu9 zu9Var = this.c;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.E0(zu9Var, true);
                return;
            default:
                c28Var.D0(zu9Var);
                return;
        }
    }
}
