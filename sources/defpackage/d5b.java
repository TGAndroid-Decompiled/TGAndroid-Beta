package defpackage;
public final class d5b implements Runnable {
    public final byte a;
    public final id1 b;

    public d5b(id1 id1Var, byte b) {
        this.a = b;
        this.b = id1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        id1 id1Var = this.b;
        switch (b) {
            case 0:
                id1Var.c();
                return;
            default:
                id1Var.c();
                return;
        }
    }
}
