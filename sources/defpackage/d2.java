package defpackage;
public abstract class d2 implements rz2 {
    public final sz2 a;

    public d2(sz2 sz2Var) {
        this.a = sz2Var;
    }

    @Override
    public final Object fold(Object obj, tv4 tv4Var) {
        return tv4Var.invoke(obj, this);
    }

    @Override
    public rz2 get(sz2 sz2Var) {
        return xme.a(this, sz2Var);
    }

    @Override
    public final sz2 getKey() {
        return this.a;
    }

    @Override
    public tz2 minusKey(sz2 sz2Var) {
        return xme.b(this, sz2Var);
    }

    @Override
    public final tz2 plus(tz2 tz2Var) {
        return xme.c(this, tz2Var);
    }
}
