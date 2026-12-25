package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ty0 implements cxc {
    public final byte a;
    public final rz0 b;

    public ty0(rz0 rz0Var, byte b) {
        this.a = b;
        this.b = rz0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rz0 rz0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                jz0 jz0Var = rz0Var.H;
                if (jz0Var != null) {
                    if (bool.booleanValue()) {
                        jz0Var.T = System.currentTimeMillis();
                        jz0Var.v("main_button_pressed", null);
                        return;
                    }
                    jz0Var.T = System.currentTimeMillis();
                    jz0Var.v("secondary_button_pressed", null);
                    return;
                }
                return;
            default:
                cn.g3(new a30(rz0Var, (TLRPC.UserFull) obj, (byte) 23));
                return;
        }
    }
}
