package defpackage;
public final class bda extends x4f {
    public final fda a;

    public bda(fda fdaVar) {
        this.a = fdaVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        fda fdaVar = this.a;
        return ((cda) fdaVar.n.get(i)).equals(fdaVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        fda fdaVar = this.a;
        if (((cda) fdaVar.n.get(i)).a.h == ((cda) fdaVar.r.get(i2)).a.h) {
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
