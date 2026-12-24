package defpackage;
public final class d60 implements Runnable {
    public final byte a;
    public final ab7 b;
    public final ye3 c;

    public d60(ab7 ab7Var, ye3 ye3Var, byte b) {
        this.a = b;
        this.b = ab7Var;
        this.c = ye3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ab7 ab7Var = this.b;
                ye3 ye3Var = this.c;
                synchronized (ye3Var) {
                }
                String str = ayc.a;
                nf3 nf3Var = ((ud4) ((h60) ab7Var.c)).a.s;
                pl R = nf3Var.R((fd7) nf3Var.d.e);
                nf3Var.V(R, 1013, new jf3(R, ye3Var, (byte) 19));
                return;
            default:
                ab7 ab7Var2 = this.b;
                ye3 ye3Var2 = this.c;
                String str2 = ayc.a;
                nf3 nf3Var2 = ((ud4) ((h60) ab7Var2.c)).a.s;
                pl U = nf3Var2.U();
                nf3Var2.V(U, 1007, new jf3(U, ye3Var2, (byte) 14));
                return;
        }
    }
}
