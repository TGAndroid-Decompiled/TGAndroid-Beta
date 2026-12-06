package defpackage;
public final class cm7 implements Runnable {
    public final byte a;
    public final em7 b;

    public cm7(em7 em7Var, byte b) {
        this.a = b;
        this.b = em7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        em7 em7Var = this.b;
        switch (b) {
            case 0:
                em7Var.z();
                return;
            case 1:
                em7Var.a();
                return;
            default:
                em7Var.o(true);
                return;
        }
    }
}
