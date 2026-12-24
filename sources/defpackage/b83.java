package defpackage;
public final class b83 implements Runnable {
    public final byte a;
    public final i73 b;
    public final w45 c;

    public b83(i73 i73Var, w45 w45Var, byte b) {
        this.a = b;
        this.b = i73Var;
        this.c = w45Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        i73 i73Var = this.b;
        switch (b) {
            case 0:
                i73Var.b(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new v45("No provider data returned", (byte) 2);
                }
                i73Var.b(obj);
                return;
            default:
                i73Var.b(obj);
                return;
        }
    }
}
