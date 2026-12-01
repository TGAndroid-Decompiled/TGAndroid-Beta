package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kw0 implements phc {
    public final byte a;
    public final ix0 b;

    public kw0(ix0 ix0Var, byte b) {
        this.a = b;
        this.b = ix0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ix0 ix0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ax0 ax0Var = ix0Var.E;
                if (ax0Var != null) {
                    if (bool.booleanValue()) {
                        ax0Var.Q = System.currentTimeMillis();
                        ax0Var.v("main_button_pressed", null);
                        return;
                    }
                    ax0Var.Q = System.currentTimeMillis();
                    ax0Var.v("secondary_button_pressed", null);
                    return;
                }
                return;
            default:
                gl.d3(new j30(ix0Var, (TLRPC.UserFull) obj, (byte) 20));
                return;
        }
    }
}
