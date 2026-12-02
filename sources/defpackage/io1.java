package defpackage;
public final class io1 implements jic {
    public final byte a;
    public final bw1 b;
    public final String c;
    public final rv0 d;

    public io1(byte b, rv0 rv0Var, bw1 bw1Var, String str) {
        this.a = b;
        this.b = bw1Var;
        this.c = str;
        this.d = rv0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rv0 rv0Var = this.d;
        String str = this.c;
        bw1 bw1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        bw1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        bw1Var.getMessagesController().m(str, true);
                    }
                    rv0Var.run();
                    k11.o(bw1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        bw1Var.getMessagesController().m(str, false);
                    }
                    rv0Var.run();
                    bw1Var.getParentActivity();
                    k11.p(str);
                    return;
                }
                return;
        }
    }
}
