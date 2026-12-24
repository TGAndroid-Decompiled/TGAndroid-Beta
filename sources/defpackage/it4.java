package defpackage;
public final class it4 implements Runnable {
    public final byte a;
    public final nt4 b;
    public final fz9 c;

    public it4(nt4 nt4Var, fz9 fz9Var, byte b) {
        this.a = b;
        this.b = nt4Var;
        this.c = fz9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fz9 fz9Var = this.c;
        nt4 nt4Var = this.b;
        nt4Var.getClass();
        switch (b) {
            case 0:
                cn.h3(new it4(nt4Var, fz9Var, (byte) 1), 320L);
                return;
            default:
                fz9Var.a(new lq3(nt4Var, (byte) 9));
                return;
        }
    }
}
