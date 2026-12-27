package defpackage;
public final class f26 implements Runnable {
    public final byte a;
    public final h26 b;
    public final ai8 c;

    public f26(h26 h26Var, ai8 ai8Var, byte b) {
        this.a = b;
        this.b = h26Var;
        this.c = ai8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ai8 ai8Var = this.c;
        h26 h26Var = this.b;
        switch (b) {
            case 0:
                an.h3(new f26(h26Var, ai8Var, (byte) 1));
                return;
            default:
                h26Var.i = ai8Var.a;
                return;
        }
    }
}
