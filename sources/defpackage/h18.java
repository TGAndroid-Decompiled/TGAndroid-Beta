package defpackage;
public final class h18 implements v49 {
    public static final mt7 c = new mt7((byte) 8);
    public static final us2 d = new us2((byte) 6);
    public zf3 a;
    public volatile v49 b;

    public h18(mt7 mt7Var, v49 v49Var) {
        this.a = mt7Var;
        this.b = v49Var;
    }

    public final void a(zf3 zf3Var) {
        v49 v49Var;
        v49 v49Var2;
        v49 v49Var3 = this.b;
        us2 us2Var = d;
        if (v49Var3 != us2Var) {
            zf3Var.e(v49Var3);
            return;
        }
        synchronized (this) {
            v49Var = this.b;
            if (v49Var != us2Var) {
                v49Var2 = v49Var;
            } else {
                this.a = new ms6(this.a, zf3Var, (byte) 12);
                v49Var2 = null;
            }
        }
        if (v49Var2 != null) {
            zf3Var.e(v49Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
