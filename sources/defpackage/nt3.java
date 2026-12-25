package defpackage;
public final class nt3 implements Runnable {
    public final byte a;
    public final st3 b;
    public final String c;

    public nt3(st3 st3Var, String str, byte b) {
        this.a = b;
        this.b = st3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        st3 st3Var = this.b;
        switch (b) {
            case 0:
                st3Var.D(str);
                return;
            default:
                st3Var.O = str;
                ls3 ls3Var = new ls3(onc.B0(onc.G0(str, null, null)), 0L, null, false);
                ls3Var.e = str;
                ls3Var.f = 2131232507;
                st3Var.b(ls3Var);
                return;
        }
    }
}
