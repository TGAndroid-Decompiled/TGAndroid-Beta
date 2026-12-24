package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uy0 implements kyc {
    public final byte a;
    public final sz0 b;

    public uy0(sz0 sz0Var, byte b) {
        this.a = b;
        this.b = sz0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        sz0 sz0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                kz0 kz0Var = sz0Var.H;
                if (kz0Var != null) {
                    if (bool.booleanValue()) {
                        kz0Var.T = System.currentTimeMillis();
                        kz0Var.v("main_button_pressed", null);
                        return;
                    }
                    kz0Var.T = System.currentTimeMillis();
                    kz0Var.v("secondary_button_pressed", null);
                    return;
                }
                return;
            default:
                cn.g3(new a30(sz0Var, (TLRPC.UserFull) obj, (byte) 23));
                return;
        }
    }
}
