package defpackage;
public final class oc4 implements Runnable {
    public final byte a;
    public final String b;
    public final vc4 c;

    public oc4(String str, vc4 vc4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = vc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vc4 vc4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                sc4.h(str).b(vc4Var);
                return;
            default:
                yc4 h = sc4.h(str);
                h.c();
                h.l = vc4Var;
                h.d();
                return;
        }
    }
}
