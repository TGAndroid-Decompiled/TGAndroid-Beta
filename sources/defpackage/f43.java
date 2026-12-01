package defpackage;
public final class f43 implements Runnable {
    public final byte a;
    public final l33 b;
    public final nx4 c;

    public f43(l33 l33Var, nx4 nx4Var, byte b) {
        this.a = b;
        this.b = l33Var;
        this.c = nx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        l33 l33Var = this.b;
        switch (b) {
            case 0:
                l33Var.a(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new mx4("No provider data returned", (byte) 2);
                }
                l33Var.a(obj);
                return;
            default:
                l33Var.a(obj);
                return;
        }
    }
}
