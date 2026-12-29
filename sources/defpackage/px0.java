package defpackage;
public final class px0 implements ubf {
    public final byte a;
    public final ny0 b;

    public px0(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                fy0 fy0Var = ny0Var.H;
                if (fy0Var != null) {
                    if (bool.booleanValue()) {
                        fy0Var.T = System.currentTimeMillis();
                        fy0Var.v("main_button_pressed", null);
                        return;
                    }
                    fy0Var.T = System.currentTimeMillis();
                    fy0Var.v("secondary_button_pressed", null);
                    return;
                }
                return;
            default:
                nm.h3(new j20(ny0Var, (l2d) obj, (byte) 23));
                return;
        }
    }
}
