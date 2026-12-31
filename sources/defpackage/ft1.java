package defpackage;
public final class ft1 implements Runnable {
    public final byte a;
    public final z77 b;

    public ft1(hba hbaVar, z77 z77Var) {
        this.a = (byte) 2;
        this.b = z77Var;
    }

    @Override
    public final void run() {
        fac facVar;
        byte b = this.a;
        z77 z77Var = this.b;
        switch (b) {
            case 0:
                z77Var.q = false;
                return;
            case 1:
                k9f.f(z77Var);
                return;
            case 2:
                if (z77Var != null && (facVar = z77Var.k) != null) {
                    facVar.reqId = 0;
                    return;
                }
                return;
            case 3:
                m60 m60Var = (m60) ave.Y4.remove(z77Var);
                if (m60Var != null) {
                    m60Var.i = null;
                    return;
                }
                return;
            default:
                ws7.f(z77Var.K1).k(118, z77Var);
                return;
        }
    }

    public ft1(z77 z77Var, byte b) {
        this.a = b;
        this.b = z77Var;
    }
}
