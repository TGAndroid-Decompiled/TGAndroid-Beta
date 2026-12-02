package defpackage;
public final class q75 implements Runnable {
    public final byte a;
    public final u65 b;
    public final String c;

    public q75(u65 u65Var, String str, byte b) {
        this.a = b;
        this.b = u65Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        u65 u65Var = this.b;
        switch (b) {
            case 0:
                u65Var.a(str);
                return;
            default:
                u65Var.a(str);
                return;
        }
    }
}
