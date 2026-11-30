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
                gl.F3(pyVar);
                return;
            default:
                zi8 zi8Var = (zi8) pyVar.g2;
                ec2 ec2Var = zi8Var.n;
                if (ec2Var != null && ec2Var.getDelegate() != null) {
                    zi8Var.n.getDelegate().l1(zi8Var.n, false);
                    return;
                }
                return;
        }
    }
}
