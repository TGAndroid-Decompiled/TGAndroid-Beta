package defpackage;
public final class i4a extends fse {
    public final m4a a;

    public i4a(m4a m4aVar) {
        this.a = m4aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        m4a m4aVar = this.a;
        return ((j4a) m4aVar.n.get(i)).equals(m4aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        m4a m4aVar = this.a;
        if (((j4a) m4aVar.n.get(i)).a.h == ((j4a) m4aVar.r.get(i2)).a.h) {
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
