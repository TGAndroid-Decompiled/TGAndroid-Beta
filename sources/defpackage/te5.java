package defpackage;
public final class te5 implements Runnable {
    public final byte a;
    public final cd5 b;
    public final String c;

    public te5(cd5 cd5Var, String str, byte b) {
        this.a = b;
        this.b = cd5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        cd5 cd5Var = this.b;
        switch (b) {
            case 0:
                cd5Var.a(str);
                return;
            default:
                cd5Var.a(str);
                return;
        }
    }
}
