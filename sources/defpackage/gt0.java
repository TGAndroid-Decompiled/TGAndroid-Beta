package defpackage;
public final class gt0 implements Runnable {
    public final byte a;
    public final kt0 b;

    public gt0(kt0 kt0Var, byte b) {
        this.a = b;
        this.b = kt0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kt0 kt0Var = this.b;
        switch (b) {
            case 0:
                kt0Var.t0();
                return;
            default:
                kt0Var.getSendMessagesHelper().q0(mha.c("/start", kt0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
        }
    }
}
