package defpackage;
public final class ob9 implements Runnable {
    public final byte a;
    public final sb9 b;

    public ob9(sb9 sb9Var, byte b) {
        this.a = b;
        this.b = sb9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sb9 sb9Var = this.b;
        switch (b) {
            case 0:
                if (!sb9Var.W && !sb9Var.V) {
                    sb9Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!sb9Var.W && !sb9Var.V) {
                    um0.d(sb9Var.I, sb9Var.h);
                    sb9Var.J.d();
                    hcd hcdVar = sb9Var.r;
                    ob9 ob9Var = new ob9(sb9Var, (byte) 0);
                    bcd bcdVar = hcdVar.H;
                    if (bcdVar != null) {
                        if (bcdVar.b != null) {
                            ob9Var.run();
                            return;
                        } else {
                            bcdVar.d = ob9Var;
                            return;
                        }
                    }
                    ob9Var.run();
                    return;
                }
                return;
        }
    }
}
