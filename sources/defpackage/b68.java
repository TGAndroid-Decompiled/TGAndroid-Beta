package defpackage;
public final class b68 implements Runnable {
    public final byte a;
    public final e68 b;

    public b68(e68 e68Var, byte b) {
        this.a = b;
        this.b = e68Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e68 e68Var = this.b;
        switch (b) {
            case 0:
                e68Var.c = null;
                lv8 lv8Var = e68Var.a;
                if (lv8Var != null) {
                    lv8Var.o2();
                    return;
                }
                return;
            default:
                e68Var.b();
                return;
        }
    }
}
