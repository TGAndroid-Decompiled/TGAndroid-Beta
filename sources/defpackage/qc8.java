package defpackage;
public final class qc8 implements Runnable {
    public final byte a;
    public final sc8 b;
    public final ty c;

    public qc8(sc8 sc8Var, ty tyVar, byte b) {
        this.a = b;
        this.b = sc8Var;
        this.c = tyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ty tyVar = this.c;
        sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                sc8Var.p(tyVar, true);
                return;
            default:
                sc8Var.f.f(new qc8(sc8Var, tyVar, (byte) 0));
                return;
        }
    }
}
