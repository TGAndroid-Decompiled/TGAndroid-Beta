package defpackage;
public final class v65 implements Runnable {
    public final byte a;
    public final z55 b;
    public final String c;

    public v65(z55 z55Var, String str, byte b) {
        this.a = b;
        this.b = z55Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        z55 z55Var = this.b;
        switch (b) {
            case 0:
                z55Var.a(str);
                return;
            default:
                z55Var.a(str);
                return;
        }
    }
}
