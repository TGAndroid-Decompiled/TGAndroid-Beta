package defpackage;
public abstract class d2 implements yz2 {
    public final zz2 a;

    public d2(zz2 zz2Var) {
        this.a = zz2Var;
    }

    @Override
    public final Object fold(Object obj, ow4 ow4Var) {
        return ow4Var.invoke(obj, this);
    }

    @Override
    public yz2 get(zz2 zz2Var) {
        return yre.a(this, zz2Var);
    }

    @Override
    public final zz2 getKey() {
        return this.a;
    }

    @Override
    public a03 minusKey(zz2 zz2Var) {
        return yre.b(this, zz2Var);
    }

    @Override
    public final a03 plus(a03 a03Var) {
        return yre.c(this, a03Var);
    }
}
