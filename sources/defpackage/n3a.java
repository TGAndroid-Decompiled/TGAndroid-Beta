package defpackage;
public final class n3a extends mre {
    public final r3a a;

    public n3a(r3a r3aVar) {
        this.a = r3aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        r3a r3aVar = this.a;
        return ((o3a) r3aVar.n.get(i)).equals(r3aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        r3a r3aVar = this.a;
        if (((o3a) r3aVar.n.get(i)).a.h == ((o3a) r3aVar.r.get(i2)).a.h) {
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
