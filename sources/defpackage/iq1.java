package defpackage;
public final class iq1 implements jhe {
    public final byte a;
    public final rx1 b;
    public final String c;
    public final fy0 d;

    public iq1(byte b, fy0 fy0Var, rx1 rx1Var, String str) {
        this.a = b;
        this.b = rx1Var;
        this.c = str;
        this.d = fy0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fy0 fy0Var = this.d;
        String str = this.c;
        rx1 rx1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        rx1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        rx1Var.getMessagesController().m(str, false);
                    }
                    fy0Var.run();
                    rx1Var.getParentActivity();
                    g31.p(str);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        rx1Var.getMessagesController().m(str, true);
                    }
                    fy0Var.run();
                    g31.o(rx1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
        }
    }
}
