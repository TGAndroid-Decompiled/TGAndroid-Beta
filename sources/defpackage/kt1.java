package defpackage;
public final class kt1 implements Runnable {
    public final byte a;
    public final lt1 b;

    public kt1(lt1 lt1Var, byte b) {
        this.a = b;
        this.b = lt1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lt1 lt1Var = this.b;
        switch (b) {
            case 0:
                ns1 ns1Var = lt1Var.I.a0;
                if (ns1Var != null) {
                    ns1Var.n1();
                    return;
                }
                return;
            default:
                ns1 ns1Var2 = lt1Var.I.a0;
                if (ns1Var2 != null) {
                    ns1Var2.U0 = false;
                    oz1 oz1Var = ns1Var2.V0;
                    if (oz1Var != null) {
                        oz1Var.s(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
