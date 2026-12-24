package defpackage;
public final class t78 implements Runnable {
    public final byte a;
    public final v78 b;
    public final oy c;

    public t78(v78 v78Var, oy oyVar, byte b) {
        this.a = b;
        this.b = v78Var;
        this.c = oyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oy oyVar = this.c;
        v78 v78Var = this.b;
        switch (b) {
            case 0:
                v78Var.p(oyVar, true);
                return;
            default:
                v78Var.f.f(new t78(v78Var, oyVar, (byte) 0));
                return;
        }
    }
}
