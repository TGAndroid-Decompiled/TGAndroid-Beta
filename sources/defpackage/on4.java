package defpackage;
public final class on4 implements Runnable {
    public final byte a;
    public final tn4 b;
    public final pw9 c;

    public on4(tn4 tn4Var, pw9 pw9Var, byte b) {
        this.a = b;
        this.b = tn4Var;
        this.c = pw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pw9 pw9Var = this.c;
        tn4 tn4Var = this.b;
        tn4Var.getClass();
        switch (b) {
            case 0:
                pl.f3(new on4(tn4Var, pw9Var, (byte) 1), 320L);
                return;
            default:
                pw9Var.a(new wl3(tn4Var, (byte) 9));
                return;
        }
    }
}
