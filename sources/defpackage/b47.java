package defpackage;
public final class b47 implements Runnable {
    public final byte a;
    public final r47 b;

    public b47(r47 r47Var, byte b) {
        this.a = b;
        this.b = r47Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r47 r47Var = this.b;
        switch (b) {
            case 0:
                r47Var.m0(new b47(r47Var, (byte) 1));
                return;
            default:
                r47Var.p0();
                return;
        }
    }
}
