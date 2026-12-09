package defpackage;
public final class g58 implements Runnable {
    public final byte a;
    public final i58 b;
    public final oy c;

    public g58(i58 i58Var, oy oyVar, byte b) {
        this.a = b;
        this.b = i58Var;
        this.c = oyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oy oyVar = this.c;
        i58 i58Var = this.b;
        switch (b) {
            case 0:
                i58Var.p(oyVar, true);
                return;
            default:
                i58Var.f.f(new g58(i58Var, oyVar, (byte) 0));
                return;
        }
    }
}
