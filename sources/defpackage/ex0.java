package defpackage;
public final class ex0 implements yjf {
    public final byte a;
    public final cy0 b;

    public ex0(cy0 cy0Var, byte b) {
        this.a = b;
        this.b = cy0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cy0 cy0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ux0 ux0Var = cy0Var.H;
                if (ux0Var != null) {
                    if (bool.booleanValue()) {
                        ux0Var.T = System.currentTimeMillis();
                        ux0Var.v("main_button_pressed", null);
                        return;
                    }
                    ux0Var.T = System.currentTimeMillis();
                    ux0Var.v("secondary_button_pressed", null);
                    return;
                }
                return;
            default:
                pm.h3(new e20(cy0Var, (t8d) obj, (byte) 23));
                return;
        }
    }
}
