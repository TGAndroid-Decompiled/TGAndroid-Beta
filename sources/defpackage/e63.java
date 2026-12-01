package defpackage;
public final class e63 implements Runnable {
    public final byte a;
    public final k63 b;

    public e63(k63 k63Var, byte b) {
        this.a = b;
        this.b = k63Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k63 k63Var = this.b;
        switch (b) {
            case 0:
                k63Var.a.invalidate();
                return;
            default:
                rt rtVar = k63Var.c;
                if (rtVar.getParent() != null) {
                    if (k63Var.d) {
                        gl.C2(rtVar);
                    } else {
                        try {
                            k63Var.b.removeView(rtVar);
                        } catch (Exception unused) {
                        }
                    }
                    bj8 bj8Var = k63Var.q;
                    if (bj8Var != null) {
                        bj8Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
