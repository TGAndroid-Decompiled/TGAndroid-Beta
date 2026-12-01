package defpackage;
public final class b79 implements Runnable {
    public final byte a;
    public final uo0 b;
    public final r69 c;

    public b79(uo0 uo0Var, r69 r69Var, byte b) {
        this.a = b;
        this.b = uo0Var;
        this.c = r69Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r69 r69Var = this.c;
        uo0 uo0Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new b79(uo0Var, r69Var, (byte) 1));
                return;
            default:
                uo0Var.removeView(r69Var);
                return;
        }
    }
}
