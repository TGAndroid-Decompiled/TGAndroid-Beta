package defpackage;
public final class uo1 implements nbf {
    public final byte a;
    public final yv1 b;
    public final String c;
    public final kw0 d;

    public uo1(byte b, kw0 kw0Var, yv1 yv1Var, String str) {
        this.a = b;
        this.b = yv1Var;
        this.c = str;
        this.d = kw0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        kw0 kw0Var = this.d;
        String str = this.c;
        yv1 yv1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        yv1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        yv1Var.getMessagesController().m(str, false);
                    }
                    kw0Var.run();
                    yv1Var.getParentActivity();
                    f21.p(str);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        yv1Var.getMessagesController().m(str, true);
                    }
                    kw0Var.run();
                    f21.o(yv1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
        }
    }
}
