package defpackage;
public final class c0a extends lne {
    public final g0a a;

    public c0a(g0a g0aVar) {
        this.a = g0aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        g0a g0aVar = this.a;
        return ((d0a) g0aVar.n.get(i)).equals(g0aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        g0a g0aVar = this.a;
        if (((d0a) g0aVar.n.get(i)).a.h == ((d0a) g0aVar.r.get(i2)).a.h) {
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
