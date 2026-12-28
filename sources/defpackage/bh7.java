package defpackage;
public final class bh7 implements d8f {
    public final byte a;
    public final gj7 b;

    public bh7(gj7 gj7Var, byte b) {
        this.a = b;
        this.b = gj7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                cad cadVar = (cad) obj;
                if (gj7Var.f5 != cadVar) {
                    gj7Var.f5 = cadVar;
                    if (cadVar != null) {
                        cn.g(gj7Var.currentAccount).f(gj7Var.f5.documents);
                    }
                    gj7Var.getNotificationCenter().k(224, new Object[0]);
                }
                gj7Var.e5 = false;
                return;
            case 1:
                nm.h3(new d77(gj7Var, (l8d) obj, (byte) 13));
                return;
            default:
                nm.h3(new re7(gj7Var, (v4d) obj, (byte) 1));
                return;
        }
    }
}
