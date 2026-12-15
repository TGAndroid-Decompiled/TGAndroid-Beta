package defpackage;
public final class ko4 implements Runnable {
    public final byte a;
    public final po4 b;
    public final ip9 c;

    public ko4(po4 po4Var, ip9 ip9Var, byte b) {
        this.a = b;
        this.b = po4Var;
        this.c = ip9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ip9 ip9Var = this.c;
        po4 po4Var = this.b;
        po4Var.getClass();
        switch (b) {
            case 0:
                bm.g3(new ko4(po4Var, ip9Var, (byte) 1), 320L);
                return;
            default:
                ip9Var.a(new bi3(po4Var, (byte) 10));
                return;
        }
    }
}
