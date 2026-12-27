package defpackage;
public final class slb implements Runnable {
    public final byte a;
    public final s26 b;

    public slb(s26 s26Var, byte b) {
        this.a = b;
        this.b = s26Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s26 s26Var = this.b;
        switch (b) {
            case 0:
                s26Var.b();
                return;
            default:
                s26Var.b();
                return;
        }
    }
}
