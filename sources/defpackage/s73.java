package defpackage;
public final class s73 implements Runnable {
    public final byte a;
    public final a73 b;
    public final r45 c;

    public s73(a73 a73Var, r45 r45Var, byte b) {
        this.a = b;
        this.b = a73Var;
        this.c = r45Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        a73 a73Var = this.b;
        switch (b) {
            case 0:
                a73Var.v(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new q45("No provider data returned", (byte) 2);
                }
                a73Var.v(obj);
                return;
            default:
                a73Var.v(obj);
                return;
        }
    }
}
