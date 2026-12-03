package defpackage;
public final class r75 implements Runnable {
    public final byte a;
    public final v65 b;
    public final String c;

    public r75(v65 v65Var, String str, byte b) {
        this.a = b;
        this.b = v65Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        v65 v65Var = this.b;
        switch (b) {
            case 0:
                v65Var.a(str);
                return;
            default:
                v65Var.a(str);
                return;
        }
    }
}
