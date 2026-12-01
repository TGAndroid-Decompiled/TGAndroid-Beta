package defpackage;
public final class g79 implements Runnable {
    public final byte a;
    public final uo0 b;
    public final w69 c;

    public g79(uo0 uo0Var, w69 w69Var, byte b) {
        this.a = b;
        this.b = uo0Var;
        this.c = w69Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w69 w69Var = this.c;
        uo0 uo0Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new g79(uo0Var, w69Var, (byte) 1));
                return;
            default:
                uo0Var.removeView(w69Var);
                return;
        }
    }
}
