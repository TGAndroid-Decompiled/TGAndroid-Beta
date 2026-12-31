package defpackage;
public final class ae7 implements yjf {
    public final byte a;
    public final gg7 b;

    public ae7(gg7 gg7Var, byte b) {
        this.a = b;
        this.b = gg7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                cld cldVar = (cld) obj;
                if (gg7Var.f5 != cldVar) {
                    gg7Var.f5 = cldVar;
                    if (cldVar != null) {
                        en.g(gg7Var.currentAccount).f(gg7Var.f5.documents);
                    }
                    gg7Var.getNotificationCenter().k(224, new Object[0]);
                }
                gg7Var.e5 = false;
                return;
            case 1:
                pm.h3(new a27(gg7Var, (ijd) obj, (byte) 15));
                return;
            default:
                pm.h3(new tb7(gg7Var, (rfd) obj, (byte) 1));
                return;
        }
    }
}
