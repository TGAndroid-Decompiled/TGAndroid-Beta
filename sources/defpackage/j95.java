package defpackage;
public final class j95 implements Runnable {
    public final byte a;
    public final t75 b;
    public final String c;

    public j95(t75 t75Var, String str, byte b) {
        this.a = b;
        this.b = t75Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        t75 t75Var = this.b;
        switch (b) {
            case 0:
                t75Var.a(str);
                return;
            default:
                t75Var.a(str);
                return;
        }
    }
}
