package defpackage;
public final class dcb implements Runnable {
    public final byte a;
    public final xd1 b;

    public dcb(xd1 xd1Var, byte b) {
        this.a = b;
        this.b = xd1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xd1 xd1Var = this.b;
        switch (b) {
            case 0:
                xd1Var.c();
                return;
            default:
                xd1Var.c();
                return;
        }
    }
}
