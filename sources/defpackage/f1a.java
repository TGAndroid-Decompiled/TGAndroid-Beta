package defpackage;
public final class f1a extends soe {
    public final j1a a;

    public f1a(j1a j1aVar) {
        this.a = j1aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        j1a j1aVar = this.a;
        return ((g1a) j1aVar.n.get(i)).equals(j1aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        j1a j1aVar = this.a;
        if (((g1a) j1aVar.n.get(i)).a.h == ((g1a) j1aVar.r.get(i2)).a.h) {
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
