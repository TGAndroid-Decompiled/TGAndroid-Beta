package defpackage;
public final class lu8 implements Runnable {
    public final byte a;
    public final qu8 b;

    public lu8(qu8 qu8Var, byte b) {
        this.a = b;
        this.b = qu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qu8 qu8Var = this.b;
        switch (b) {
            case 0:
                cm2 cm2Var = qu8Var.h;
                if (cm2Var != null) {
                    cm2Var.close();
                    return;
                }
                return;
            default:
                qu8Var.a();
                return;
        }
    }
}
