package defpackage;
public final class g7a extends hxe {
    public final k7a a;

    public g7a(k7a k7aVar) {
        this.a = k7aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        k7a k7aVar = this.a;
        return ((h7a) k7aVar.n.get(i)).equals(k7aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        k7a k7aVar = this.a;
        if (((h7a) k7aVar.n.get(i)).a.h == ((h7a) k7aVar.r.get(i2)).a.h) {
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
