package defpackage;
public final class tb5 implements Runnable {
    public final byte a;
    public final ca5 b;
    public final String c;

    public tb5(ca5 ca5Var, String str, byte b) {
        this.a = b;
        this.b = ca5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ca5 ca5Var = this.b;
        switch (b) {
            case 0:
                ca5Var.a(str);
                return;
            default:
                ca5Var.a(str);
                return;
        }
    }
}
