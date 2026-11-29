package defpackage;
public final class ho1 implements kfc {
    public final byte a;
    public final zv1 b;
    public final String c;
    public final tv0 d;

    public ho1(byte b, tv0 tv0Var, zv1 zv1Var, String str) {
        this.a = b;
        this.b = zv1Var;
        this.c = str;
        this.d = tv0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        tv0 tv0Var = this.d;
        String str = this.c;
        zv1 zv1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        zv1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        zv1Var.getMessagesController().m(str, true);
                    }
                    tv0Var.run();
                    m11.o(zv1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        zv1Var.getMessagesController().m(str, false);
                    }
                    tv0Var.run();
                    zv1Var.getParentActivity();
                    m11.p(str);
                    return;
                }
                return;
        }
    }
}
