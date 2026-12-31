package defpackage;
public final class co1 implements rjf {
    public final byte a;
    public final wu1 b;
    public final String c;
    public final zv0 d;

    public co1(byte b, zv0 zv0Var, wu1 wu1Var, String str) {
        this.a = b;
        this.b = wu1Var;
        this.c = str;
        this.d = zv0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        zv0 zv0Var = this.d;
        String str = this.c;
        wu1 wu1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        wu1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        wu1Var.getMessagesController().m(str, false);
                    }
                    zv0Var.run();
                    wu1Var.getParentActivity();
                    j4h.p(str);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        wu1Var.getMessagesController().m(str, true);
                    }
                    zv0Var.run();
                    j4h.o(wu1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
        }
    }
}
