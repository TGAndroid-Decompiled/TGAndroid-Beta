package defpackage;
public final class uub implements ft4 {
    public final lvb a;

    public uub(lvb lvbVar) {
        this.a = lvbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        lvb lvbVar = this.a;
        kvb kvbVar = lvbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        an.o3(kvbVar, z);
        kvb kvbVar2 = lvbVar.n;
        if (i > 0) {
            z2 = true;
        }
        an.r3(kvbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
