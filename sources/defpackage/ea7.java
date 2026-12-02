package defpackage;
public final class ea7 implements Runnable {
    public final byte a;
    public final ta7 b;

    public ea7(ta7 ta7Var, byte b) {
        this.a = b;
        this.b = ta7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ta7 ta7Var = this.b;
        switch (b) {
            case 0:
                ta7Var.l();
                return;
            case 1:
                ta7Var.getClass();
                eva.f(false);
                eva evaVar = ta7Var.i0;
                if (evaVar != null) {
                    evaVar.b(ta7Var.F);
                }
                ol.d3(new ea7(ta7Var, (byte) 0));
                return;
            case 2:
                eva.f(false);
                eva evaVar2 = ta7Var.i0;
                if (evaVar2 != null) {
                    evaVar2.b(ta7Var.F);
                }
                ol.d3(new ea7(ta7Var, (byte) 3));
                return;
            default:
                ta7Var.k();
                return;
        }
    }
}
