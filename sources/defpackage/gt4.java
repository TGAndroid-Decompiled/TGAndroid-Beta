package defpackage;
public final class gt4 implements Runnable {
    public final byte a;
    public final lt4 b;
    public final yw9 c;

    public gt4(lt4 lt4Var, yw9 yw9Var, byte b) {
        this.a = b;
        this.b = lt4Var;
        this.c = yw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yw9 yw9Var = this.c;
        lt4 lt4Var = this.b;
        lt4Var.getClass();
        switch (b) {
            case 0:
                cn.h3(new gt4(lt4Var, yw9Var, (byte) 1), 320L);
                return;
            default:
                yw9Var.a(new jq3(lt4Var, (byte) 9));
                return;
        }
    }
}
