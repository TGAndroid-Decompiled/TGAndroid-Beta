package defpackage;
public final class fa5 implements Runnable {
    public final byte a;
    public final o85 b;
    public final String c;

    public fa5(o85 o85Var, String str, byte b) {
        this.a = b;
        this.b = o85Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        o85 o85Var = this.b;
        switch (b) {
            case 0:
                o85Var.a(str);
                return;
            default:
                o85Var.a(str);
                return;
        }
    }
}
