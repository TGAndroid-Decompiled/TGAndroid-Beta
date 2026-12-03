package defpackage;
public final class v1a extends rpe {
    public final z1a a;

    public v1a(z1a z1aVar) {
        this.a = z1aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        z1a z1aVar = this.a;
        return ((w1a) z1aVar.n.get(i)).equals(z1aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        z1a z1aVar = this.a;
        if (((w1a) z1aVar.n.get(i)).a.h == ((w1a) z1aVar.r.get(i2)).a.h) {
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
