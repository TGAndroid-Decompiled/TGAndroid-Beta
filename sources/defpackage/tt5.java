package defpackage;
public final class tt5 implements Runnable {
    public final byte a;
    public final vt5 b;
    public final j68 c;

    public tt5(vt5 vt5Var, j68 j68Var, byte b) {
        this.a = b;
        this.b = vt5Var;
        this.c = j68Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j68 j68Var = this.c;
        vt5 vt5Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new tt5(vt5Var, j68Var, (byte) 1));
                return;
            default:
                vt5Var.i = j68Var.a;
                return;
        }
    }
}
