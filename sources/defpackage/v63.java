package defpackage;
public final class v63 implements Runnable {
    public final byte a;
    public final b73 b;

    public v63(b73 b73Var, byte b) {
        this.a = b;
        this.b = b73Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b73 b73Var = this.b;
        switch (b) {
            case 0:
                b73Var.a.invalidate();
                return;
            default:
                u6a u6aVar = b73Var.c;
                if (u6aVar.getParent() != null) {
                    if (b73Var.d) {
                        nm.F2(u6aVar);
                    } else {
                        try {
                            b73Var.b.removeView(u6aVar);
                        } catch (Exception unused) {
                        }
                    }
                    qy8 qy8Var = b73Var.q;
                    if (qy8Var != null) {
                        qy8Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
