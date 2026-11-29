package defpackage;
public final class aeb implements ul4 {
    public final seb a;

    public aeb(seb sebVar) {
        this.a = sebVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        seb sebVar = this.a;
        reb rebVar = sebVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        hm.j3(rebVar, z);
        reb rebVar2 = sebVar.n;
        if (i > 0) {
            z2 = true;
        }
        hm.m3(rebVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
