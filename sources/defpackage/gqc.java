package defpackage;
public final class gqc implements Runnable {
    public final byte a;
    public final sgc b;
    public final kc3 c;

    public gqc(sgc sgcVar, kc3 kc3Var, byte b) {
        this.a = b;
        this.b = sgcVar;
        this.c = kc3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                sgc sgcVar = this.b;
                kc3 kc3Var = this.c;
                String str = pmc.a;
                zc3 zc3Var = ((m94) ((hqc) sgcVar.c)).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1015, new vc3(U, kc3Var, (byte) 24));
                return;
            default:
                sgc sgcVar2 = this.b;
                kc3 kc3Var2 = this.c;
                synchronized (kc3Var2) {
                }
                String str2 = pmc.a;
                r94 r94Var = ((m94) ((hqc) sgcVar2.c)).a;
                zc3 zc3Var2 = r94Var.s;
                ok R = zc3Var2.R((a67) zc3Var2.d.e);
                zc3Var2.V(R, 1020, new ow2(R, kc3Var2, (byte) 16));
                r94Var.S = null;
                return;
        }
    }
}
