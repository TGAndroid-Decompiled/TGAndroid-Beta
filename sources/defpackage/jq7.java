package defpackage;
public final class jq7 implements Runnable {
    public final byte a;
    public final mq7 b;
    public final cz9 c;
    public final String d;

    public jq7(mq7 mq7Var, cz9 cz9Var, String str, byte b) {
        this.a = b;
        this.b = mq7Var;
        this.c = cz9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        cz9 cz9Var = this.c;
        mq7 mq7Var = this.b;
        switch (b) {
            case 0:
                cz9Var.dismiss();
                gl.g(str);
                p31.b0(mq7Var.a).i(ue6.M0(2131742844, null)).j();
                return;
            case 1:
                mq7Var.getClass();
                cz9Var.dismiss();
                gl.g("@".concat(str));
                p31.b0(mq7Var.a).i(ue6.M0(2131743312, null)).j();
                return;
            case 2:
                cz9Var.dismiss();
                gl.g(str);
                p31.b0(mq7Var.a).i(ue6.M0(2131752526, null)).j();
                return;
            default:
                cz9Var.dismiss();
                gl.g(str);
                p31.b0(mq7Var.a).i(ue6.M0(2131746054, null)).j();
                return;
        }
    }
}
