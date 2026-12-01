package defpackage;
public final class g1a extends toe {
    public final k1a a;

    public g1a(k1a k1aVar) {
        this.a = k1aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        k1a k1aVar = this.a;
        return ((h1a) k1aVar.n.get(i)).equals(k1aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        k1a k1aVar = this.a;
        if (((h1a) k1aVar.n.get(i)).a.h == ((h1a) k1aVar.r.get(i2)).a.h) {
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
