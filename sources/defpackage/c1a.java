package defpackage;
public final class c1a extends poe {
    public final g1a a;

    public c1a(g1a g1aVar) {
        this.a = g1aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        g1a g1aVar = this.a;
        return ((d1a) g1aVar.n.get(i)).equals(g1aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        g1a g1aVar = this.a;
        if (((d1a) g1aVar.n.get(i)).a.h == ((d1a) g1aVar.r.get(i2)).a.h) {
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
