package defpackage;
public final class h53 implements Runnable {
    public final byte a;
    public final n53 b;

    public h53(n53 n53Var, byte b) {
        this.a = b;
        this.b = n53Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n53 n53Var = this.b;
        switch (b) {
            case 0:
                n53Var.a.invalidate();
                return;
            default:
                o2a o2aVar = n53Var.c;
                if (o2aVar.getParent() != null) {
                    if (n53Var.d) {
                        pm.F2(o2aVar);
                    } else {
                        try {
                            n53Var.b.removeView(o2aVar);
                        } catch (Exception unused) {
                        }
                    }
                    nv8 nv8Var = n53Var.q;
                    if (nv8Var != null) {
                        nv8Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
