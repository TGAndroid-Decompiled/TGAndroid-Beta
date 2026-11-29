package defpackage;
public final class q55 implements Runnable {
    public final byte a;
    public final i45 b;
    public final String c;

    public q55(i45 i45Var, String str, byte b) {
        this.a = b;
        this.b = i45Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        i45 i45Var = this.b;
        switch (b) {
            case 0:
                i45Var.a(str);
                return;
            default:
                i45Var.a(str);
                return;
        }
    }
}
