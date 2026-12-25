package defpackage;
public final class mq1 implements vwc {
    public final byte a;
    public final wx1 b;
    public final String c;
    public final jy0 d;

    public mq1(byte b, jy0 jy0Var, wx1 wx1Var, String str) {
        this.a = b;
        this.b = wx1Var;
        this.c = str;
        this.d = jy0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jy0 jy0Var = this.d;
        String str = this.c;
        wx1 wx1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        wx1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        wx1Var.getMessagesController().m(str, false);
                    }
                    jy0Var.run();
                    wx1Var.getParentActivity();
                    k31.p(str);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        wx1Var.getMessagesController().m(str, true);
                    }
                    jy0Var.run();
                    k31.o(wx1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
        }
    }
}
