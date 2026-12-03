package defpackage;
public final class js0 implements Runnable {
    public final byte a;
    public final ps0 b;

    public js0(ps0 ps0Var, byte b) {
        this.a = b;
        this.b = ps0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                ps0Var.l0();
                return;
            default:
                ps0Var.getSendMessagesHelper().q0(bda.b("/start", ps0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
        }
    }
}
