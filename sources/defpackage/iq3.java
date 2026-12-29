package defpackage;
public final class iq3 implements Runnable {
    public final byte a;
    public final nq3 b;
    public final String c;

    public iq3(nq3 nq3Var, String str, byte b) {
        this.a = b;
        this.b = nq3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        nq3 nq3Var = this.b;
        switch (b) {
            case 0:
                nq3Var.D(str);
                return;
            default:
                nq3Var.O = str;
                hp3 hp3Var = new hp3(h2f.B0(h2f.H0(str, null, null)), 0L, null, false);
                hp3Var.e = str;
                hp3Var.f = 2131232507;
                nq3Var.b(hp3Var);
                return;
        }
    }
}
