package defpackage;
public final class hy7 implements n19 {
    public static final at7 c = new at7((byte) 4);
    public static final yr2 d = new yr2((byte) 6);
    public xe3 a;
    public volatile n19 b;

    public hy7(at7 at7Var, n19 n19Var) {
        this.a = at7Var;
        this.b = n19Var;
    }

    public final void a(xe3 xe3Var) {
        n19 n19Var;
        n19 n19Var2;
        n19 n19Var3 = this.b;
        yr2 yr2Var = d;
        if (n19Var3 != yr2Var) {
            xe3Var.f(n19Var3);
            return;
        }
        synchronized (this) {
            n19Var = this.b;
            if (n19Var != yr2Var) {
                n19Var2 = n19Var;
            } else {
                this.a = new xp6(this.a, xe3Var, (byte) 11);
                n19Var2 = null;
            }
        }
        if (n19Var2 != null) {
            xe3Var.f(n19Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
