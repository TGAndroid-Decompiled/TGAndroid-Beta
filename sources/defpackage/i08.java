package defpackage;

import org.telegram.tgnet.TLMethod;
public final class i08 implements Runnable {
    public final byte a;
    public final y08 b;
    public final u08 c;

    public i08(y08 y08Var, u08 u08Var, byte b) {
        this.a = b;
        this.b = y08Var;
        this.c = u08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u08 u08Var = this.c;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.z1(u08Var);
                return;
            default:
                y08Var.getClass();
                u08Var.K = null;
                ?? tLMethod = new TLMethod();
                tLMethod.max_position = u08Var.J;
                y08Var.getConnectionsManager().sendRequest(tLMethod, new c08(y08Var, (byte) 1));
                return;
        }
    }
}
