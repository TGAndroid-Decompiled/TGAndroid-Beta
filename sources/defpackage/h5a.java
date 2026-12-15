package defpackage;
public final class h5a extends bue {
    public final l5a a;

    public h5a(l5a l5aVar) {
        this.a = l5aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        l5a l5aVar = this.a;
        return ((i5a) l5aVar.n.get(i)).equals(l5aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        l5a l5aVar = this.a;
        if (((i5a) l5aVar.n.get(i)).a.h == ((i5a) l5aVar.r.get(i2)).a.h) {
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
