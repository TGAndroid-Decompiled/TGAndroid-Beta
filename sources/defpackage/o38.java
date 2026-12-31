package defpackage;
public final class o38 implements Runnable {
    public final byte a;
    public final q38 b;
    public final yy c;

    public o38(q38 q38Var, yy yyVar, byte b) {
        this.a = b;
        this.b = q38Var;
        this.c = yyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yy yyVar = this.c;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.p(yyVar, true);
                return;
            default:
                q38Var.f.f(new o38(q38Var, yyVar, (byte) 0));
                return;
        }
    }
}
