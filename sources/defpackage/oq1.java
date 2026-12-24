package defpackage;
public final class oq1 implements dyc {
    public final byte a;
    public final yx1 b;
    public final String c;
    public final ky0 d;

    public oq1(byte b, ky0 ky0Var, yx1 yx1Var, String str) {
        this.a = b;
        this.b = yx1Var;
        this.c = str;
        this.d = ky0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ky0 ky0Var = this.d;
        String str = this.c;
        yx1 yx1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        yx1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        yx1Var.getMessagesController().m(str, false);
                    }
                    ky0Var.run();
                    yx1Var.getParentActivity();
                    m31.p(str);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        yx1Var.getMessagesController().m(str, true);
                    }
                    ky0Var.run();
                    m31.o(yx1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
        }
    }
}
