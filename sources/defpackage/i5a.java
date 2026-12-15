package defpackage;
public final class i5a extends due {
    public final m5a a;

    public i5a(m5a m5aVar) {
        this.a = m5aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        m5a m5aVar = this.a;
        return ((j5a) m5aVar.n.get(i)).equals(m5aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        m5a m5aVar = this.a;
        if (((j5a) m5aVar.n.get(i)).a.h == ((j5a) m5aVar.r.get(i2)).a.h) {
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
