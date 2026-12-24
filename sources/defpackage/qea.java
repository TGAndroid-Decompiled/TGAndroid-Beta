package defpackage;
public final class qea extends k7f {
    public final uea a;

    public qea(uea ueaVar) {
        this.a = ueaVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        uea ueaVar = this.a;
        return ((rea) ueaVar.n.get(i)).equals(ueaVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        uea ueaVar = this.a;
        if (((rea) ueaVar.n.get(i)).a.h == ((rea) ueaVar.r.get(i2)).a.h) {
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
