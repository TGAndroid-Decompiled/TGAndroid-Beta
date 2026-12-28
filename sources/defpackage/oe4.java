package defpackage;
public final class oe4 implements Runnable {
    public final byte a;
    public final String b;
    public final xe4 c;

    public oe4(String str, xe4 xe4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = xe4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xe4 xe4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ue4.h(str).b(xe4Var);
                return;
            default:
                af4 h = ue4.h(str);
                h.c();
                h.l = xe4Var;
                h.d();
                return;
        }
    }
}
