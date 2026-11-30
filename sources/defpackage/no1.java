package defpackage;
public final class no1 implements Runnable {
    public final byte a;
    public final py b;

    public no1(py pyVar, byte b) {
        this.a = b;
        this.b = pyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        py pyVar = this.b;
        switch (b) {
            case 0:
                hl.F3(pyVar);
                return;
            default:
                ik8 ik8Var = (ik8) pyVar.g2;
                fc2 fc2Var = ik8Var.n;
                if (fc2Var != null && fc2Var.getDelegate() != null) {
                    ik8Var.n.getDelegate().l1(ik8Var.n, false);
                    return;
                }
                return;
        }
    }
}
