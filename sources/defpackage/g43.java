package defpackage;
public final class g43 implements Runnable {
    public final byte a;
    public final o33 b;
    public final qw4 c;

    public g43(o33 o33Var, qw4 qw4Var, byte b) {
        this.a = b;
        this.b = o33Var;
        this.c = qw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        o33 o33Var = this.b;
        switch (b) {
            case 0:
                o33Var.a(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new pw4("No provider data returned", (byte) 2);
                }
                o33Var.a(obj);
                return;
            default:
                o33Var.a(obj);
                return;
        }
    }
}
