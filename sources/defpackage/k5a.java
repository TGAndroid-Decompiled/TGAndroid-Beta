package defpackage;
public final class k5a extends fue {
    public final o5a a;

    public k5a(o5a o5aVar) {
        this.a = o5aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        o5a o5aVar = this.a;
        return ((l5a) o5aVar.n.get(i)).equals(o5aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        o5a o5aVar = this.a;
        if (((l5a) o5aVar.n.get(i)).a.h == ((l5a) o5aVar.r.get(i2)).a.h) {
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
