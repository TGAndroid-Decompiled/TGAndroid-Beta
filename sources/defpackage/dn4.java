package defpackage;
public final class dn4 implements Runnable {
    public final byte a;
    public final in4 b;
    public final an9 c;

    public dn4(in4 in4Var, an9 an9Var, byte b) {
        this.a = b;
        this.b = in4Var;
        this.c = an9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        an9 an9Var = this.c;
        in4 in4Var = this.b;
        in4Var.getClass();
        switch (b) {
            case 0:
                ol.e3(new dn4(in4Var, an9Var, (byte) 1), 320L);
                return;
            default:
                an9Var.a(new wl3(in4Var, (byte) 9));
                return;
        }
    }
}
