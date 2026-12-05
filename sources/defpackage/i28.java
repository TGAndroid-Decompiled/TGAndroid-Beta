package defpackage;
public final class i28 implements Runnable {
    public final byte a;
    public final fib b;

    public i28(fib fibVar, byte b) {
        this.a = b;
        this.b = fibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fib fibVar = this.b;
        switch (b) {
            case 0:
                y28 y28Var = fibVar.i2;
                if (y28Var != null) {
                    y28Var.D0();
                    return;
                }
                return;
            default:
                fibVar.y2.q1.setVisibility(8);
                return;
        }
    }
}
