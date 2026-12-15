package defpackage;
public final class ho4 implements Runnable {
    public final byte a;
    public final mo4 b;
    public final kq9 c;

    public ho4(mo4 mo4Var, kq9 kq9Var, byte b) {
        this.a = b;
        this.b = mo4Var;
        this.c = kq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kq9 kq9Var = this.c;
        mo4 mo4Var = this.b;
        mo4Var.getClass();
        switch (b) {
            case 0:
                bm.g3(new ho4(mo4Var, kq9Var, (byte) 1), 320L);
                return;
            default:
                kq9Var.a(new sm3(mo4Var, (byte) 9));
                return;
        }
    }
}
