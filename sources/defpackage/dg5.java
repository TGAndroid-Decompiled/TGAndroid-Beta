package defpackage;
public final class dg5 implements Runnable {
    public final byte a;
    public final je5 b;
    public final String c;

    public dg5(je5 je5Var, String str, byte b) {
        this.a = b;
        this.b = je5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        je5 je5Var = this.b;
        switch (b) {
            case 0:
                je5Var.a(str);
                return;
            default:
                je5Var.a(str);
                return;
        }
    }
}
