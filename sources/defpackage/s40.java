package defpackage;
public final class s40 implements Runnable {
    public final byte a;
    public final vj2 b;
    public final Exception c;

    public s40(vj2 vj2Var, Exception exc, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        vj2 vj2Var = this.b;
        switch (b) {
            case 0:
                String str = gmc.a;
                zc3 zc3Var = ((j94) ((x40) vj2Var.c)).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1029, new vc3(U, exc, (byte) 5));
                return;
            default:
                String str2 = gmc.a;
                zc3 zc3Var2 = ((j94) ((x40) vj2Var.c)).a.s;
                ok U2 = zc3Var2.U();
                zc3Var2.V(U2, 1014, new vc3(U2, exc, (byte) 27));
                return;
        }
    }
}
