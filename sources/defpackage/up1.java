package defpackage;
public final class up1 implements Runnable {
    public final byte a;
    public final uz b;

    public up1(uz uzVar, byte b) {
        this.a = b;
        this.b = uzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uz uzVar = this.b;
        switch (b) {
            case 0:
                ul.G3(uzVar);
                return;
            default:
                rn8 rn8Var = (rn8) uzVar.g2;
                qd2 qd2Var = rn8Var.n;
                if (qd2Var != null && qd2Var.getDelegate() != null) {
                    rn8Var.n.getDelegate().o1(rn8Var.n, false);
                    return;
                }
                return;
        }
    }
}
