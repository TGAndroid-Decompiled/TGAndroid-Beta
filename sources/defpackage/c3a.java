package defpackage;
public final class c3a extends hre {
    public final g3a a;

    public c3a(g3a g3aVar) {
        this.a = g3aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        g3a g3aVar = this.a;
        return ((d3a) g3aVar.n.get(i)).equals(g3aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        g3a g3aVar = this.a;
        if (((d3a) g3aVar.n.get(i)).a.h == ((d3a) g3aVar.r.get(i2)).a.h) {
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
