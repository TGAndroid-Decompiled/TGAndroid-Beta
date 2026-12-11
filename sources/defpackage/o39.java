package defpackage;
public final class o39 implements Runnable {
    public final byte a;
    public final s39 b;

    public o39(s39 s39Var, byte b) {
        this.a = b;
        this.b = s39Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s39 s39Var = this.b;
        switch (b) {
            case 0:
                if (!s39Var.T && !s39Var.S) {
                    s39Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!s39Var.T && !s39Var.S) {
                    em0.d(s39Var.F, s39Var.h);
                    s39Var.G.d();
                    tzc tzcVar = s39Var.r;
                    o39 o39Var = new o39(s39Var, (byte) 0);
                    nzc nzcVar = tzcVar.E;
                    if (nzcVar != null) {
                        if (nzcVar.b != null) {
                            o39Var.run();
                            return;
                        } else {
                            nzcVar.d = o39Var;
                            return;
                        }
                    }
                    o39Var.run();
                    return;
                }
                return;
        }
    }
}
