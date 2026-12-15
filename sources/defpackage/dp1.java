package defpackage;
public final class dp1 implements smc {
    public final byte a;
    public final gw1 b;
    public final String c;
    public final xw0 d;

    public dp1(byte b, xw0 xw0Var, gw1 gw1Var, String str) {
        this.a = b;
        this.b = gw1Var;
        this.c = str;
        this.d = xw0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xw0 xw0Var = this.d;
        String str = this.c;
        gw1 gw1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        gw1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        gw1Var.getMessagesController().m(str, true);
                    }
                    xw0Var.run();
                    v11.o(gw1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        gw1Var.getMessagesController().m(str, false);
                    }
                    xw0Var.run();
                    gw1Var.getParentActivity();
                    v11.p(str);
                    return;
                }
                return;
        }
    }
}
