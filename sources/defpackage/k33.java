package defpackage;
public final class k33 implements Runnable {
    public final byte a;
    public final s23 b;
    public final qw4 c;

    public k33(s23 s23Var, qw4 qw4Var, byte b) {
        this.a = b;
        this.b = s23Var;
        this.c = qw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        s23 s23Var = this.b;
        switch (b) {
            case 0:
                s23Var.a(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new pw4("No provider data returned", (byte) 2);
                }
                s23Var.a(obj);
                return;
            default:
                s23Var.a(obj);
                return;
        }
    }
}
