package defpackage;
public abstract class c2 implements fz2 {
    public final gz2 a;

    public c2(gz2 gz2Var) {
        this.a = gz2Var;
    }

    @Override
    public final Object fold(Object obj, kx4 kx4Var) {
        return kx4Var.invoke(obj, this);
    }

    @Override
    public fz2 get(gz2 gz2Var) {
        return wdh.a(this, gz2Var);
    }

    @Override
    public final gz2 getKey() {
        return this.a;
    }

    @Override
    public hz2 minusKey(gz2 gz2Var) {
        return wdh.b(this, gz2Var);
    }

    @Override
    public final hz2 plus(hz2 hz2Var) {
        return wdh.c(this, hz2Var);
    }
}
