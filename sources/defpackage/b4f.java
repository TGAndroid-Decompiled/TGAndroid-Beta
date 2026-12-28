package defpackage;
public final class b4f implements fz2, gz2 {
    public static final b4f a = new Object();

    @Override
    public final Object fold(Object obj, kx4 kx4Var) {
        return kx4Var.invoke(obj, this);
    }

    @Override
    public final fz2 get(gz2 gz2Var) {
        return wdh.a(this, gz2Var);
    }

    @Override
    public final hz2 minusKey(gz2 gz2Var) {
        return wdh.b(this, gz2Var);
    }

    @Override
    public final hz2 plus(hz2 hz2Var) {
        return wdh.c(this, hz2Var);
    }

    @Override
    public final gz2 getKey() {
        return this;
    }
}
