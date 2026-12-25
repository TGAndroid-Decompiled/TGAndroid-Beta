package defpackage;
public final class qda extends f6f {
    public final uda a;

    public qda(uda udaVar) {
        this.a = udaVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        uda udaVar = this.a;
        return ((rda) udaVar.n.get(i)).equals(udaVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        uda udaVar = this.a;
        if (((rda) udaVar.n.get(i)).a.h == ((rda) udaVar.r.get(i2)).a.h) {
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
