package defpackage;
public final class g68 implements Runnable {
    public final byte a;
    public final i68 b;
    public final cz c;

    public g68(i68 i68Var, cz czVar, byte b) {
        this.a = b;
        this.b = i68Var;
        this.c = czVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cz czVar = this.c;
        i68 i68Var = this.b;
        switch (b) {
            case 0:
                i68Var.p(czVar, true);
                return;
            default:
                i68Var.f.f(new g68(i68Var, czVar, (byte) 0));
                return;
        }
    }
}
