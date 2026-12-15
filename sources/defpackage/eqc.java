package defpackage;
public final class eqc implements Runnable {
    public final byte a;
    public final qgc b;
    public final kc3 c;

    public eqc(qgc qgcVar, kc3 kc3Var, byte b) {
        this.a = b;
        this.b = qgcVar;
        this.c = kc3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qgc qgcVar = this.b;
                kc3 kc3Var = this.c;
                String str = nmc.a;
                zc3 zc3Var = ((l94) ((fqc) qgcVar.c)).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1015, new vc3(U, kc3Var, (byte) 24));
                return;
            default:
                qgc qgcVar2 = this.b;
                kc3 kc3Var2 = this.c;
                synchronized (kc3Var2) {
                }
                String str2 = nmc.a;
                q94 q94Var = ((l94) ((fqc) qgcVar2.c)).a;
                zc3 zc3Var2 = q94Var.s;
                ok R = zc3Var2.R((z57) zc3Var2.d.e);
                zc3Var2.V(R, 1020, new ow2(R, kc3Var2, (byte) 16));
                q94Var.S = null;
                return;
        }
    }
}
