package defpackage;
public final class bcc implements qy2, ry2 {
    public static final bcc a = new Object();

    @Override
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(obj, this);
    }

    @Override
    public final qy2 get(ry2 ry2Var) {
        return r7e.a(this, ry2Var);
    }

    @Override
    public final sy2 minusKey(ry2 ry2Var) {
        return r7e.b(this, ry2Var);
    }

    @Override
    public final sy2 plus(sy2 sy2Var) {
        return r7e.c(this, sy2Var);
    }

    @Override
    public final ry2 getKey() {
        return this;
    }
}
