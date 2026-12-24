package defpackage;
public final class so1 implements vpc {
    public final byte a;
    public final zv1 b;
    public final String c;
    public final tw0 d;

    public so1(byte b, tw0 tw0Var, zv1 zv1Var, String str) {
        this.a = b;
        this.b = zv1Var;
        this.c = str;
        this.d = tw0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        tw0 tw0Var = this.d;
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
                    tw0Var.run();
                    s11.o(zv1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        zv1Var.getMessagesController().m(str, false);
                    }
                    tw0Var.run();
                    zv1Var.getParentActivity();
                    s11.p(str);
                    return;
                }
                return;
        }
    }
}
