package defpackage;
public final class i68 implements Runnable {
    public final byte a;
    public final bnb b;

    public i68(bnb bnbVar, byte b) {
        this.a = b;
        this.b = bnbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bnb bnbVar = this.b;
        switch (b) {
            case 0:
                a78 a78Var = bnbVar.R1;
                if (a78Var != null) {
                    a78Var.E0();
                    return;
                }
                return;
            default:
                bnbVar.h2.q1.setVisibility(8);
                return;
        }
    }
}
