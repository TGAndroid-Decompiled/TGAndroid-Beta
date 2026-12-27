package defpackage;
public final class iea extends uqg {
    public final mea a;

    public iea(mea meaVar) {
        this.a = meaVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        mea meaVar = this.a;
        return ((jea) meaVar.n.get(i)).equals(meaVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        mea meaVar = this.a;
        if (((jea) meaVar.n.get(i)).a.h == ((jea) meaVar.r.get(i2)).a.h) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        return this.a.r.size();
    }

    @Override
    public final int d() {
        return this.a.n.size();
    }
}
