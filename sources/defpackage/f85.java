package defpackage;
public final class f85 implements Runnable {
    public final byte a;
    public final j75 b;
    public final String c;

    public f85(j75 j75Var, String str, byte b) {
        this.a = b;
        this.b = j75Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        j75 j75Var = this.b;
        switch (b) {
            case 0:
                j75Var.a(str);
                return;
            default:
                j75Var.a(str);
                return;
        }
    }
}
