package defpackage;
public final class rb5 implements Runnable {
    public final byte a;
    public final aa5 b;
    public final String c;

    public rb5(aa5 aa5Var, String str, byte b) {
        this.a = b;
        this.b = aa5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        aa5 aa5Var = this.b;
        switch (b) {
            case 0:
                aa5Var.a(str);
                return;
            default:
                aa5Var.a(str);
                return;
        }
    }
}
