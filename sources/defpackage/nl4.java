package defpackage;
public final class nl4 implements Runnable {
    public final byte a;
    public final sl4 b;
    public final hl9 c;

    public nl4(sl4 sl4Var, hl9 hl9Var, byte b) {
        this.a = b;
        this.b = sl4Var;
        this.c = hl9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hl9 hl9Var = this.c;
        sl4 sl4Var = this.b;
        sl4Var.getClass();
        switch (b) {
            case 0:
                hl.e3(new nl4(sl4Var, hl9Var, (byte) 1), 320L);
                return;
            default:
                hl9Var.a(new lk3(sl4Var, (byte) 9));
                return;
        }
    }
}
