package defpackage;
public final class m50 implements Runnable {
    public final byte a;
    public final v37 b;
    public final tb3 c;

    public m50(v37 v37Var, tb3 tb3Var, byte b) {
        this.a = b;
        this.b = v37Var;
        this.c = tb3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                v37 v37Var = this.b;
                tb3 tb3Var = this.c;
                synchronized (tb3Var) {
                }
                String str = t7f.a;
                ic3 ic3Var = ((y94) ((q50) v37Var.c)).a.s;
                al R = ic3Var.R((a67) ic3Var.d.e);
                ic3Var.V(R, 1013, new ec3(R, tb3Var, (byte) 19));
                return;
            default:
                v37 v37Var2 = this.b;
                tb3 tb3Var2 = this.c;
                String str2 = t7f.a;
                ic3 ic3Var2 = ((y94) ((q50) v37Var2.c)).a.s;
                al U = ic3Var2.U();
                ic3Var2.V(U, 1007, new ec3(U, tb3Var2, (byte) 14));
                return;
        }
    }
}
