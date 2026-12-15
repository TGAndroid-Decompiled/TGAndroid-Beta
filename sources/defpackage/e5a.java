package defpackage;
public final class e5a extends rte {
    public final i5a a;

    public e5a(i5a i5aVar) {
        this.a = i5aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        i5a i5aVar = this.a;
        return ((f5a) i5aVar.n.get(i)).equals(i5aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        i5a i5aVar = this.a;
        if (((f5a) i5aVar.n.get(i)).a.h == ((f5a) i5aVar.r.get(i2)).a.h) {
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
