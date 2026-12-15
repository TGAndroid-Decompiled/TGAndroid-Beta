package defpackage;
public final class fm9 implements Runnable {
    public final byte a;
    public final jm9 b;

    public fm9(jm9 jm9Var, byte b) {
        this.a = b;
        this.b = jm9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jm9 jm9Var = this.b;
        switch (b) {
            case 0:
                jm9Var.T0();
                return;
            default:
                jm9Var.d2.O(true);
                bm.g3(new fm9(jm9Var, (byte) 0), 150L);
                return;
        }
    }
}
