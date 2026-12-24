package defpackage;
public final class f60 implements Runnable {
    public final byte a;
    public final ab7 b;
    public final sye c;

    public f60(ab7 ab7Var, sye syeVar, byte b) {
        this.a = b;
        this.b = ab7Var;
        this.c = syeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sye syeVar = this.c;
        ab7 ab7Var = this.b;
        switch (b) {
            case 0:
                String str = ayc.a;
                nf3 nf3Var = ((ud4) ((h60) ab7Var.c)).a.s;
                pl U = nf3Var.U();
                nf3Var.V(U, 1032, new mf3(U, syeVar, (byte) 11));
                return;
            default:
                String str2 = ayc.a;
                nf3 nf3Var2 = ((ud4) ((h60) ab7Var.c)).a.s;
                pl U2 = nf3Var2.U();
                nf3Var2.V(U2, 1031, new jf3(U2, syeVar, (byte) 24));
                return;
        }
    }
}
