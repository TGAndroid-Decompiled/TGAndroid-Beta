package defpackage;
public final class fw7 implements kz8 {
    public static final c17 c = new c17((byte) 29);
    public static final bs2 d = new bs2((byte) 6);
    public af3 a;
    public volatile kz8 b;

    public fw7(c17 c17Var, kz8 kz8Var) {
        this.a = c17Var;
        this.b = kz8Var;
    }

    public final void a(af3 af3Var) {
        kz8 kz8Var;
        kz8 kz8Var2;
        kz8 kz8Var3 = this.b;
        bs2 bs2Var = d;
        if (kz8Var3 != bs2Var) {
            af3Var.g(kz8Var3);
            return;
        }
        synchronized (this) {
            kz8Var = this.b;
            if (kz8Var != bs2Var) {
                kz8Var2 = kz8Var;
            } else {
                this.a = new qo6(this.a, af3Var, (byte) 11);
                kz8Var2 = null;
            }
        }
        if (kz8Var2 != null) {
            af3Var.g(kz8Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
