package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cx0 implements mkc {
    public final byte a;
    public final ay0 b;

    public cx0(ay0 ay0Var, byte b) {
        this.a = b;
        this.b = ay0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ay0 ay0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                sx0 sx0Var = ay0Var.E;
                if (sx0Var != null) {
                    if (bool.booleanValue()) {
                        sx0Var.Q = System.currentTimeMillis();
                        sx0Var.v("main_button_pressed", null);
                        return;
                    }
                    sx0Var.Q = System.currentTimeMillis();
                    sx0Var.v("secondary_button_pressed", null);
                    return;
                }
                return;
            default:
                ul.e3(new c40(ay0Var, (TLRPC.UserFull) obj, (byte) 20));
                return;
        }
    }
}
