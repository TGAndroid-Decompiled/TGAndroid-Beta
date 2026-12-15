package defpackage;
public final class v40 implements Runnable {
    public final byte a;
    public final vj2 b;
    public final xl5 c;

    public v40(vj2 vj2Var, xl5 xl5Var, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = xl5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xl5 xl5Var = this.c;
        vj2 vj2Var = this.b;
        switch (b) {
            case 0:
                String str = gmc.a;
                zc3 zc3Var = ((j94) ((x40) vj2Var.c)).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1032, new yc3(U, xl5Var, (byte) 7));
                return;
            default:
                String str2 = gmc.a;
                zc3 zc3Var2 = ((j94) ((x40) vj2Var.c)).a.s;
                ok U2 = zc3Var2.U();
                zc3Var2.V(U2, 1031, new vc3(U2, xl5Var, (byte) 20));
                return;
        }
    }
}
