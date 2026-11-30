package defpackage;
public final class do7 implements Runnable {
    public final byte a;
    public final go7 b;
    public final ww9 c;
    public final String d;

    public do7(go7 go7Var, ww9 ww9Var, String str, byte b) {
        this.a = b;
        this.b = go7Var;
        this.c = ww9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ww9 ww9Var = this.c;
        go7 go7Var = this.b;
        switch (b) {
            case 0:
                ww9Var.dismiss();
                gl.g(str);
                e31.b0(go7Var.a).i(sc6.M0(2131742844, null)).j();
                return;
            case 1:
                go7Var.getClass();
                ww9Var.dismiss();
                gl.g("@".concat(str));
                e31.b0(go7Var.a).i(sc6.M0(2131743312, null)).j();
                return;
            case 2:
                ww9Var.dismiss();
                gl.g(str);
                e31.b0(go7Var.a).i(sc6.M0(2131752526, null)).j();
                return;
            default:
                ww9Var.dismiss();
                gl.g(str);
                e31.b0(go7Var.a).i(sc6.M0(2131746054, null)).j();
                return;
        }
    }
}
