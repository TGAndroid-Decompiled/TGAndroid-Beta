package defpackage;
public final class t40 implements Runnable {
    public final byte a;
    public final vj2 b;
    public final kc3 c;

    public t40(vj2 vj2Var, kc3 kc3Var, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = kc3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                vj2 vj2Var = this.b;
                kc3 kc3Var = this.c;
                synchronized (kc3Var) {
                }
                String str = pmc.a;
                zc3 zc3Var = ((m94) ((x40) vj2Var.c)).a.s;
                ok R = zc3Var.R((a67) zc3Var.d.e);
                zc3Var.V(R, 1013, new vc3(R, kc3Var, (byte) 15));
                return;
            default:
                vj2 vj2Var2 = this.b;
                kc3 kc3Var2 = this.c;
                String str2 = pmc.a;
                zc3 zc3Var2 = ((m94) ((x40) vj2Var2.c)).a.s;
                ok U = zc3Var2.U();
                zc3Var2.V(U, 1007, new vc3(U, kc3Var2, (byte) 10));
                return;
        }
    }
}
