package defpackage;
public final class hu3 implements Runnable {
    public final byte a;
    public final ju3 b;
    public final ku3 c;

    public hu3(ju3 ju3Var, ku3 ku3Var, byte b) {
        this.a = b;
        this.b = ju3Var;
        this.c = ku3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ku3 ku3Var = this.c;
        ju3 ju3Var = this.b;
        switch (b) {
            case 0:
                ku3Var.I(ju3Var.a, ju3Var.b);
                return;
            default:
                ku3Var.y(ju3Var.a, ju3Var.b);
                return;
        }
    }
}
