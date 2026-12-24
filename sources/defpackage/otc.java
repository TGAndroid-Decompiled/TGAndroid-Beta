package defpackage;
public final class otc implements Runnable {
    public final byte a;
    public final zob b;
    public final fc3 c;

    public otc(zob zobVar, fc3 fc3Var, byte b) {
        this.a = b;
        this.b = zobVar;
        this.c = fc3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zob zobVar = this.b;
                fc3 fc3Var = this.c;
                String str = spc.a;
                uc3 uc3Var = ((j94) ((qtc) zobVar.c)).a.s;
                ok U = uc3Var.U();
                uc3Var.V(U, 1015, new qc3(U, fc3Var, (byte) 24));
                return;
            default:
                zob zobVar2 = this.b;
                fc3 fc3Var2 = this.c;
                synchronized (fc3Var2) {
                }
                String str2 = spc.a;
                o94 o94Var = ((j94) ((qtc) zobVar2.c)).a;
                uc3 uc3Var2 = o94Var.s;
                ok R = uc3Var2.R((f77) uc3Var2.d.e);
                uc3Var2.V(R, 1020, new uv2(R, fc3Var2, (byte) 17));
                o94Var.S = null;
                return;
        }
    }
}
