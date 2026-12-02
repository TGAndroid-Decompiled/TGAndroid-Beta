package defpackage;
public final class en4 implements Runnable {
    public final byte a;
    public final jn4 b;
    public final bn9 c;

    public en4(jn4 jn4Var, bn9 bn9Var, byte b) {
        this.a = b;
        this.b = jn4Var;
        this.c = bn9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bn9 bn9Var = this.c;
        jn4 jn4Var = this.b;
        jn4Var.getClass();
        switch (b) {
            case 0:
                ol.e3(new en4(jn4Var, bn9Var, (byte) 1), 320L);
                return;
            default:
                bn9Var.a(new wl3(jn4Var, (byte) 9));
                return;
        }
    }
}
