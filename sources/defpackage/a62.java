package defpackage;
public final class a62 implements Runnable {
    public final byte a;
    public final i62 b;
    public final hq5 c;

    public a62(i62 i62Var, hq5 hq5Var, byte b) {
        this.a = b;
        this.b = i62Var;
        this.c = hq5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hq5 hq5Var = this.c;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((mo2) hq5Var).x();
                } catch (Exception unused) {
                }
                bm.f3(new a62(i62Var, hq5Var, (byte) 1));
                return;
            default:
                i62Var.j0(hq5Var);
                return;
        }
    }
}
