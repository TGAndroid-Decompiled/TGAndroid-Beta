package defpackage;
public final class qs0 implements Runnable {
    public final byte a;
    public final vs0 b;

    public qs0(vs0 vs0Var, byte b) {
        this.a = b;
        this.b = vs0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vs0 vs0Var = this.b;
        switch (b) {
            case 0:
                vs0Var.l0();
                return;
            default:
                vs0Var.getSendMessagesHelper().q0(nia.b("/start", vs0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
        }
    }
}
