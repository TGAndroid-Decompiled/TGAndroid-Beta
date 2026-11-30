package defpackage;
public final class kp7 implements Runnable {
    public final byte a;
    public final np7 b;
    public final dy9 c;
    public final String d;

    public kp7(np7 np7Var, dy9 dy9Var, String str, byte b) {
        this.a = b;
        this.b = np7Var;
        this.c = dy9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        dy9 dy9Var = this.c;
        np7 np7Var = this.b;
        switch (b) {
            case 0:
                dy9Var.dismiss();
                hl.g(str);
                e31.b0(np7Var.a).i(xd6.M0(2131742844, null)).j();
                return;
            case 1:
                np7Var.getClass();
                dy9Var.dismiss();
                hl.g("@".concat(str));
                e31.b0(np7Var.a).i(xd6.M0(2131743312, null)).j();
                return;
            case 2:
                dy9Var.dismiss();
                hl.g(str);
                e31.b0(np7Var.a).i(xd6.M0(2131752526, null)).j();
                return;
            default:
                dy9Var.dismiss();
                hl.g(str);
                e31.b0(np7Var.a).i(xd6.M0(2131746054, null)).j();
                return;
        }
    }
}
