package defpackage;
public final class mq7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final fz9 c;
    public final String d;

    public mq7(pq7 pq7Var, fz9 fz9Var, String str, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = fz9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        fz9 fz9Var = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                fz9Var.dismiss();
                gl.g(str);
                p31.b0(pq7Var.a).i(ve6.M0(2131742844, null)).j();
                return;
            case 1:
                pq7Var.getClass();
                fz9Var.dismiss();
                gl.g("@".concat(str));
                p31.b0(pq7Var.a).i(ve6.M0(2131743312, null)).j();
                return;
            case 2:
                fz9Var.dismiss();
                gl.g(str);
                p31.b0(pq7Var.a).i(ve6.M0(2131752526, null)).j();
                return;
            default:
                fz9Var.dismiss();
                gl.g(str);
                p31.b0(pq7Var.a).i(ve6.M0(2131746054, null)).j();
                return;
        }
    }
}
