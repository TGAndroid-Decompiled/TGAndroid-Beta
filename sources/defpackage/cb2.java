package defpackage;
public final class cb2 implements Runnable {
    public final byte a;
    public final t04 b;

    public cb2(t04 t04Var, byte b) {
        this.a = b;
        this.b = t04Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t04 t04Var = this.b;
        switch (b) {
            case 0:
                s04 s04Var = t04Var.d;
                s04Var.requestFocus();
                cn.I3(s04Var);
                return;
            default:
                cn.x1(t04Var.d);
                return;
        }
    }
}
