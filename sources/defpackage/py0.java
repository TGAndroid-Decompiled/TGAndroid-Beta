package defpackage;

import org.telegram.tgnet.TLRPC;
public final class py0 implements qhe {
    public final byte a;
    public final nz0 b;

    public py0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                fz0 fz0Var = nz0Var.H;
                if (fz0Var != null) {
                    if (bool.booleanValue()) {
                        fz0Var.T = System.currentTimeMillis();
                        fz0Var.v("main_button_pressed", null);
                        return;
                    }
                    fz0Var.T = System.currentTimeMillis();
                    fz0Var.v("secondary_button_pressed", null);
                    return;
                }
                return;
            default:
                an.h3(new y20(nz0Var, (TLRPC.UserFull) obj, (byte) 23));
                return;
        }
    }
}
