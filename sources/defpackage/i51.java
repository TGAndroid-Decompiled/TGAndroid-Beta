package defpackage;
public final class i51 implements Runnable {
    public final byte a;
    public final p51 b;

    public i51(p51 p51Var, byte b) {
        this.a = b;
        this.b = p51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p51 p51Var = this.b;
        switch (b) {
            case 0:
                p51Var.k0();
                return;
            case 1:
                p51Var.o0();
                return;
            default:
                i51 i51Var = p51Var.e;
                bm.r(i51Var);
                bm.g3(i51Var, 5000L);
                return;
        }
    }
}
