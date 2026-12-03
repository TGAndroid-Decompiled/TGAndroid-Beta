package defpackage;
public final class p75 implements Runnable {
    public final byte a;
    public final t65 b;
    public final String c;

    public p75(t65 t65Var, String str, byte b) {
        this.a = b;
        this.b = t65Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        t65 t65Var = this.b;
        switch (b) {
            case 0:
                t65Var.a(str);
                return;
            default:
                t65Var.a(str);
                return;
        }
    }
}
