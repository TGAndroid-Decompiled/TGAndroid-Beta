package defpackage;
public final class n08 implements v39 {
    public static final ts7 c = new ts7((byte) 8);
    public static final qs2 d = new qs2((byte) 6);
    public wf3 a;
    public volatile v39 b;

    public n08(ts7 ts7Var, v39 v39Var) {
        this.a = ts7Var;
        this.b = v39Var;
    }

    public final void a(wf3 wf3Var) {
        v39 v39Var;
        v39 v39Var2;
        v39 v39Var3 = this.b;
        qs2 qs2Var = d;
        if (v39Var3 != qs2Var) {
            wf3Var.g(v39Var3);
            return;
        }
        synchronized (this) {
            v39Var = this.b;
            if (v39Var != qs2Var) {
                v39Var2 = v39Var;
            } else {
                this.a = new ir6(this.a, wf3Var, (byte) 11);
                v39Var2 = null;
            }
        }
        if (v39Var2 != null) {
            wf3Var.g(v39Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
