package defpackage;
public final class hi7 implements ubf {
    public final byte a;
    public final mk7 b;

    public hi7(mk7 mk7Var, byte b) {
        this.a = b;
        this.b = mk7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                wcd wcdVar = (wcd) obj;
                if (mk7Var.f5 != wcdVar) {
                    mk7Var.f5 = wcdVar;
                    if (wcdVar != null) {
                        cn.g(mk7Var.currentAccount).f(mk7Var.f5.documents);
                    }
                    mk7Var.getNotificationCenter().k(224, new Object[0]);
                }
                mk7Var.e5 = false;
                return;
            case 1:
                nm.h3(new y57(mk7Var, (fbd) obj, (byte) 16));
                return;
            default:
                nm.h3(new yf7(mk7Var, (p7d) obj, (byte) 1));
                return;
        }
    }
}
