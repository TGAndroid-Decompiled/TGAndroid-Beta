package defpackage;
public final class ncf implements Runnable {
    public final byte a;
    public final cj9 b;
    public final tb3 c;

    public ncf(cj9 cj9Var, tb3 tb3Var, byte b) {
        this.a = b;
        this.b = cj9Var;
        this.c = tb3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cj9 cj9Var = this.b;
                tb3 tb3Var = this.c;
                String str = t7f.a;
                ic3 ic3Var = ((y94) ((pcf) cj9Var.c)).a.s;
                al U = ic3Var.U();
                ic3Var.V(U, 1015, new ec3(U, tb3Var, (byte) 28));
                return;
            default:
                cj9 cj9Var2 = this.b;
                tb3 tb3Var2 = this.c;
                synchronized (tb3Var2) {
                }
                String str2 = t7f.a;
                ea4 ea4Var = ((y94) ((pcf) cj9Var2.c)).a;
                ic3 ic3Var2 = ea4Var.s;
                al R = ic3Var2.R((a67) ic3Var2.d.e);
                ic3Var2.V(R, 1020, new zn2(R, tb3Var2, (byte) 18));
                ea4Var.S = null;
                return;
        }
    }
}
