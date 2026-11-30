package defpackage;
public final class v45 implements Runnable {
    public final byte a;
    public final s45 b;
    public final String c;

    public v45(s45 s45Var, String str, byte b) {
        this.a = b;
        this.b = s45Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        s45 s45Var = this.b;
        switch (b) {
            case 0:
                s45Var.a(str);
                return;
            default:
                s45Var.a(str);
                return;
        }
    }
}
