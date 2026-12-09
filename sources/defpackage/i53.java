package defpackage;
public final class i53 implements Runnable {
    public final byte a;
    public final p43 b;
    public final az4 c;

    public i53(p43 p43Var, az4 az4Var, byte b) {
        this.a = b;
        this.b = p43Var;
        this.c = az4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        p43 p43Var = this.b;
        switch (b) {
            case 0:
                p43Var.F(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new zy4("No provider data returned", (byte) 2);
                }
                p43Var.F(obj);
                return;
            default:
                p43Var.F(obj);
                return;
        }
    }
}
