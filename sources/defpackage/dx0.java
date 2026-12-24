package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dx0 implements cqc {
    public final byte a;
    public final by0 b;

    public dx0(by0 by0Var, byte b) {
        this.a = b;
        this.b = by0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        by0 by0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                tx0 tx0Var = by0Var.E;
                if (tx0Var != null) {
                    if (bool.booleanValue()) {
                        tx0Var.Q = System.currentTimeMillis();
                        tx0Var.v("main_button_pressed", null);
                        return;
                    }
                    tx0Var.Q = System.currentTimeMillis();
                    tx0Var.v("secondary_button_pressed", null);
                    return;
                }
                return;
            default:
                bm.g3(new d40(by0Var, (TLRPC.UserFull) obj, (byte) 21));
                return;
        }
    }
}
