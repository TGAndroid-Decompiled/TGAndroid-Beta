package defpackage;
public final class pc8 implements Runnable {
    public final byte a;
    public final sc8 b;

    public pc8(sc8 sc8Var, byte b) {
        this.a = b;
        this.b = sc8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                sc8Var.c = null;
                it8 it8Var = sc8Var.a;
                if (it8Var != null) {
                    it8Var.B1();
                    return;
                }
                return;
            default:
                sc8Var.b();
                return;
        }
    }
}
