package defpackage;

import org.telegram.tgnet.TLMethod;
public final class ct7 implements Runnable {
    public final byte a;
    public final st7 b;
    public final ot7 c;

    public ct7(st7 st7Var, ot7 ot7Var, byte b) {
        this.a = b;
        this.b = st7Var;
        this.c = ot7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ot7 ot7Var = this.c;
        st7 st7Var = this.b;
        switch (b) {
            case 0:
                st7Var.z1(ot7Var);
                return;
            default:
                st7Var.getClass();
                ot7Var.K = null;
                ?? tLMethod = new TLMethod();
                tLMethod.max_position = ot7Var.J;
                st7Var.getConnectionsManager().sendRequest(tLMethod, new ws7(st7Var, (byte) 1));
                return;
        }
    }
}
