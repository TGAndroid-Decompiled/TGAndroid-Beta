package defpackage;
public final class ip1 implements zkc {
    public final byte a;
    public final kw1 b;
    public final String c;
    public final cw0 d;

    public ip1(byte b, cw0 cw0Var, kw1 kw1Var, String str) {
        this.a = b;
        this.b = kw1Var;
        this.c = str;
        this.d = cw0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cw0 cw0Var = this.d;
        String str = this.c;
        kw1 kw1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        kw1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        kw1Var.getMessagesController().m(str, true);
                    }
                    cw0Var.run();
                    v11.o(kw1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        kw1Var.getMessagesController().m(str, false);
                    }
                    cw0Var.run();
                    kw1Var.getParentActivity();
                    v11.p(str);
                    return;
                }
                return;
        }
    }
}
