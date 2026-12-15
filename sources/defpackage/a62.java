package defpackage;
public final class a62 implements Runnable {
    public final byte a;
    public final i62 b;
    public final jq5 c;

    public a62(i62 i62Var, jq5 jq5Var, byte b) {
        this.a = b;
        this.b = i62Var;
        this.c = jq5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jq5 jq5Var = this.c;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((mo2) jq5Var).x();
                } catch (Exception unused) {
                }
                bm.f3(new a62(i62Var, jq5Var, (byte) 1));
                return;
            default:
                i62Var.j0(jq5Var);
                return;
        }
    }
}
