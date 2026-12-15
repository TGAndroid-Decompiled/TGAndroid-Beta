package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hx0 implements xmc {
    public final byte a;
    public final fy0 b;

    public hx0(fy0 fy0Var, byte b) {
        this.a = b;
        this.b = fy0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fy0 fy0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                xx0 xx0Var = fy0Var.E;
                if (xx0Var != null) {
                    if (bool.booleanValue()) {
                        xx0Var.Q = System.currentTimeMillis();
                        xx0Var.v("main_button_pressed", null);
                        return;
                    }
                    xx0Var.Q = System.currentTimeMillis();
                    xx0Var.v("secondary_button_pressed", null);
                    return;
                }
                return;
            default:
                bm.f3(new d40(fy0Var, (TLRPC.UserFull) obj, (byte) 21));
                return;
        }
    }
}
