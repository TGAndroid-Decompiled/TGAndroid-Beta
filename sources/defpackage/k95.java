package defpackage;
public final class k95 implements Runnable {
    public final byte a;
    public final u75 b;
    public final String c;

    public k95(u75 u75Var, String str, byte b) {
        this.a = b;
        this.b = u75Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        u75 u75Var = this.b;
        switch (b) {
            case 0:
                u75Var.a(str);
                return;
            default:
                u75Var.a(str);
                return;
        }
    }
}
