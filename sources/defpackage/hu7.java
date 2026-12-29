package defpackage;

import org.telegram.tgnet.TLMethod;
public final class hu7 implements Runnable {
    public final byte a;
    public final xu7 b;
    public final tu7 c;

    public hu7(xu7 xu7Var, tu7 tu7Var, byte b) {
        this.a = b;
        this.b = xu7Var;
        this.c = tu7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tu7 tu7Var = this.c;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                xu7Var.z1(tu7Var);
                return;
            default:
                xu7Var.getClass();
                tu7Var.K = null;
                ?? tLMethod = new TLMethod();
                tLMethod.max_position = tu7Var.J;
                xu7Var.getConnectionsManager().sendRequest(tLMethod, new bu7(xu7Var, (byte) 1));
                return;
        }
    }
}
