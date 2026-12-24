package defpackage;
public final class c60 implements Runnable {
    public final byte a;
    public final ab7 b;
    public final Exception c;

    public c60(ab7 ab7Var, Exception exc, byte b) {
        this.a = b;
        this.b = ab7Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        ab7 ab7Var = this.b;
        switch (b) {
            case 0:
                String str = ayc.a;
                nf3 nf3Var = ((ud4) ((h60) ab7Var.c)).a.s;
                pl U = nf3Var.U();
                nf3Var.V(U, 1029, new jf3(U, exc, (byte) 9));
                return;
            default:
                String str2 = ayc.a;
                nf3 nf3Var2 = ((ud4) ((h60) ab7Var.c)).a.s;
                pl U2 = nf3Var2.U();
                nf3Var2.V(U2, 1014, new mf3(U2, exc, (byte) 1));
                return;
        }
    }
}
