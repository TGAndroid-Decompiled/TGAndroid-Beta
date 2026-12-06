package defpackage;
public final class dp1 implements fkc {
    public final byte a;
    public final gw1 b;
    public final String c;
    public final xv0 d;

    public dp1(byte b, xv0 xv0Var, gw1 gw1Var, String str) {
        this.a = b;
        this.b = gw1Var;
        this.c = str;
        this.d = xv0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xv0 xv0Var = this.d;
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
                    xv0Var.run();
                    q11.o(gw1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        gw1Var.getMessagesController().m(str, false);
                    }
                    xv0Var.run();
                    gw1Var.getParentActivity();
                    q11.p(str);
                    return;
                }
                return;
        }
    }
}
