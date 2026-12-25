package defpackage;
public final class t98 implements od9 {
    public static final rs7 c = new rs7((byte) 14);
    public static final mv2 d = new mv2((byte) 6);
    public dk3 a;
    public volatile od9 b;

    public t98(rs7 rs7Var, od9 od9Var) {
        this.a = rs7Var;
        this.b = od9Var;
    }

    public final void a(dk3 dk3Var) {
        od9 od9Var;
        od9 od9Var2;
        od9 od9Var3 = this.b;
        mv2 mv2Var = d;
        if (od9Var3 != mv2Var) {
            dk3Var.k(od9Var3);
            return;
        }
        synchronized (this) {
            od9Var = this.b;
            if (od9Var != mv2Var) {
                od9Var2 = od9Var;
            } else {
                this.a = new tu6(this.a, dk3Var, (byte) 15);
                od9Var2 = null;
            }
        }
        if (od9Var2 != null) {
            dk3Var.k(od9Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
