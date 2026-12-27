package defpackage;
public final class r93 implements Runnable {
    public final byte a;
    public final x93 b;

    public r93(x93 x93Var, byte b) {
        this.a = b;
        this.b = x93Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x93 x93Var = this.b;
        switch (b) {
            case 0:
                x93Var.a.invalidate();
                return;
            default:
                pga pgaVar = x93Var.c;
                if (pgaVar.getParent() != null) {
                    if (x93Var.d) {
                        an.F2(pgaVar);
                    } else {
                        try {
                            x93Var.b.removeView(pgaVar);
                        } catch (Exception unused) {
                        }
                    }
                    d99 d99Var = x93Var.q;
                    if (d99Var != null) {
                        d99Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
