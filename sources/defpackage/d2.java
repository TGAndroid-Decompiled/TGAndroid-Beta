package defpackage;
public abstract class d2 implements mz2 {
    public final nz2 a;

    public d2(nz2 nz2Var) {
        this.a = nz2Var;
    }

    @Override
    public final Object fold(Object obj, ov4 ov4Var) {
        return ov4Var.invoke(obj, this);
    }

    @Override
    public mz2 get(nz2 nz2Var) {
        return eme.a(this, nz2Var);
    }

    @Override
    public final nz2 getKey() {
        return this.a;
    }

    @Override
    public oz2 minusKey(nz2 nz2Var) {
        return eme.b(this, nz2Var);
    }

    @Override
    public final oz2 plus(oz2 oz2Var) {
        return eme.c(this, oz2Var);
    }
}
