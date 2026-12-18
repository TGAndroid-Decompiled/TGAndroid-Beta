package defpackage;
public final class qp1 implements rvc {
    public final byte a;
    public final zw1 b;
    public final String c;
    public final lx0 d;

    public qp1(byte b, lx0 lx0Var, zw1 zw1Var, String str) {
        this.a = b;
        this.b = zw1Var;
        this.c = str;
        this.d = lx0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        lx0 lx0Var = this.d;
        String str = this.c;
        zw1 zw1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        zw1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        zw1Var.getMessagesController().m(str, false);
                    }
                    lx0Var.run();
                    zw1Var.getParentActivity();
                    l21.p(str);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        zw1Var.getMessagesController().m(str, true);
                    }
                    lx0Var.run();
                    l21.o(zw1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
        }
    }
}
