package defpackage;
public final class e79 implements Runnable {
    public final byte a;
    public final uo0 b;
    public final u69 c;

    public e79(uo0 uo0Var, u69 u69Var, byte b) {
        this.a = b;
        this.b = uo0Var;
        this.c = u69Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u69 u69Var = this.c;
        uo0 uo0Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new e79(uo0Var, u69Var, (byte) 1));
                return;
            default:
                uo0Var.removeView(u69Var);
                return;
        }
    }
}
