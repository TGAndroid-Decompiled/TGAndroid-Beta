package defpackage;
public final class os0 implements Runnable {
    public final byte a;
    public final us0 b;

    public os0(us0 us0Var, byte b) {
        this.a = b;
        this.b = us0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        us0 us0Var = this.b;
        switch (b) {
            case 0:
                us0Var.l0();
                return;
            default:
                us0Var.getSendMessagesHelper().q0(tea.b("/start", us0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
        }
    }
}
