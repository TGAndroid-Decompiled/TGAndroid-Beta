package defpackage;
public final class jn1 implements zec {
    public final byte a;
    public final cv1 b;
    public final String c;
    public final tu0 d;

    public jn1(byte b, tu0 tu0Var, cv1 cv1Var, String str) {
        this.a = b;
        this.b = cv1Var;
        this.c = str;
        this.d = tu0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        tu0 tu0Var = this.d;
        String str = this.c;
        cv1 cv1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        cv1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        cv1Var.getMessagesController().m(str, true);
                    }
                    tu0Var.run();
                    n01.o(cv1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        cv1Var.getMessagesController().m(str, false);
                    }
                    tu0Var.run();
                    cv1Var.getParentActivity();
                    n01.p(str);
                    return;
                }
                return;
        }
    }
}
