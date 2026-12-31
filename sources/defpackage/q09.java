package defpackage;
public final class q09 implements Runnable {
    public final byte a;
    public final u09 b;

    public q09(u09 u09Var, byte b) {
        this.a = b;
        this.b = u09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u09 u09Var = this.b;
        switch (b) {
            case 0:
                if (!u09Var.W && !u09Var.V) {
                    pm0.d(u09Var.I, u09Var.h);
                    u09Var.J.d();
                    i0g i0gVar = u09Var.r;
                    q09 q09Var = new q09(u09Var, (byte) 1);
                    c0g c0gVar = i0gVar.H;
                    if (c0gVar != null) {
                        if (c0gVar.b != null) {
                            q09Var.run();
                            return;
                        } else {
                            c0gVar.d = q09Var;
                            return;
                        }
                    }
                    q09Var.run();
                    return;
                }
                return;
            default:
                if (!u09Var.W && !u09Var.V) {
                    u09Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
