package defpackage;
public final class cs4 implements Runnable {
    public final byte a;
    public final hs4 b;
    public final nx9 c;

    public cs4(hs4 hs4Var, nx9 nx9Var, byte b) {
        this.a = b;
        this.b = hs4Var;
        this.c = nx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nx9 nx9Var = this.c;
        hs4 hs4Var = this.b;
        hs4Var.getClass();
        switch (b) {
            case 0:
                cm.g3(new cs4(hs4Var, nx9Var, (byte) 1), 320L);
                return;
            default:
                nx9Var.a(new gp3(hs4Var, (byte) 9));
                return;
        }
    }
}
