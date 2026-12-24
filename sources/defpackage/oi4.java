package defpackage;
public final class oi4 implements Runnable {
    public final byte a;
    public final String b;
    public final xi4 c;

    public oi4(String str, xi4 xi4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = xi4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xi4 xi4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ui4.h(str).b(xi4Var);
                return;
            default:
                zi4 h = ui4.h(str);
                h.c();
                h.l = xi4Var;
                h.d();
                return;
        }
    }
}
