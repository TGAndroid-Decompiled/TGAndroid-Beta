package defpackage;
public final class hk3 implements Runnable {
    public final byte a;
    public final pk3 b;

    public hk3(pk3 pk3Var, byte b) {
        this.a = b;
        this.b = pk3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pk3 pk3Var = this.b;
        switch (b) {
            case 0:
                for (ck3 ck3Var : pk3Var.S.f0) {
                    ((a66) ck3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                pk3Var.K();
                return;
        }
    }
}
