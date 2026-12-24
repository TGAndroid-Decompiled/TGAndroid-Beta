package defpackage;
public final class o73 implements Runnable {
    public final byte a;
    public final u73 b;

    public o73(u73 u73Var, byte b) {
        this.a = b;
        this.b = u73Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u73 u73Var = this.b;
        switch (b) {
            case 0:
                u73Var.a.invalidate();
                return;
            default:
                k9a k9aVar = u73Var.c;
                if (k9aVar.getParent() != null) {
                    if (u73Var.d) {
                        bm.F2(k9aVar);
                    } else {
                        try {
                            u73Var.b.removeView(k9aVar);
                        } catch (Exception unused) {
                        }
                    }
                    j69 j69Var = u73Var.q;
                    if (j69Var != null) {
                        j69Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
