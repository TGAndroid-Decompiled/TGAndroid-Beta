package defpackage;
public final class ma8 implements ke9 {
    public static final bt7 c = new bt7((byte) 14);
    public static final gv2 d = new gv2((byte) 6);
    public wj3 a;
    public volatile ke9 b;

    public ma8(bt7 bt7Var, ke9 ke9Var) {
        this.a = bt7Var;
        this.b = ke9Var;
    }

    public final void a(wj3 wj3Var) {
        ke9 ke9Var;
        ke9 ke9Var2;
        ke9 ke9Var3 = this.b;
        gv2 gv2Var = d;
        if (ke9Var3 != gv2Var) {
            wj3Var.g(ke9Var3);
            return;
        }
        synchronized (this) {
            ke9Var = this.b;
            if (ke9Var != gv2Var) {
                ke9Var2 = ke9Var;
            } else {
                this.a = new tt6(this.a, wj3Var, (byte) 16);
                ke9Var2 = null;
            }
        }
        if (ke9Var2 != null) {
            wj3Var.g(ke9Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
