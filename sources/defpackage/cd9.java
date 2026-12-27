package defpackage;
public final class cd9 implements Runnable {
    public final byte a;
    public final gd9 b;

    public cd9(gd9 gd9Var, byte b) {
        this.a = b;
        this.b = gd9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gd9 gd9Var = this.b;
        switch (b) {
            case 0:
                if (!gd9Var.W && !gd9Var.V) {
                    gd9Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!gd9Var.W && !gd9Var.V) {
                    rn0.d(gd9Var.I, gd9Var.h);
                    gd9Var.J.d();
                    cye cyeVar = gd9Var.r;
                    cd9 cd9Var = new cd9(gd9Var, (byte) 0);
                    vxe vxeVar = cyeVar.H;
                    if (vxeVar != null) {
                        if (vxeVar.b != null) {
                            cd9Var.run();
                            return;
                        } else {
                            vxeVar.d = cd9Var;
                            return;
                        }
                    }
                    cd9Var.run();
                    return;
                }
                return;
        }
    }
}
