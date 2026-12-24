package defpackage;
public final class p53 implements Runnable {
    public final byte a;
    public final w43 b;
    public final vz4 c;

    public p53(w43 w43Var, vz4 vz4Var, byte b) {
        this.a = b;
        this.b = w43Var;
        this.c = vz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        w43 w43Var = this.b;
        switch (b) {
            case 0:
                w43Var.b(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new uz4("No provider data returned", (byte) 2);
                }
                w43Var.b(obj);
                return;
            default:
                w43Var.b(obj);
                return;
        }
    }
}
