package defpackage;
public final class jo4 implements Runnable {
    public final byte a;
    public final oo4 b;
    public final hp9 c;

    public jo4(oo4 oo4Var, hp9 hp9Var, byte b) {
        this.a = b;
        this.b = oo4Var;
        this.c = hp9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hp9 hp9Var = this.c;
        oo4 oo4Var = this.b;
        oo4Var.getClass();
        switch (b) {
            case 0:
                bm.g3(new jo4(oo4Var, hp9Var, (byte) 1), 320L);
                return;
            default:
                hp9Var.a(new bi3(oo4Var, (byte) 10));
                return;
        }
    }
}
