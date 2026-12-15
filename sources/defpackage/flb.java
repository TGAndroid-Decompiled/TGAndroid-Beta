package defpackage;
public final class flb implements oo4 {
    public final xlb a;

    public flb(xlb xlbVar) {
        this.a = xlbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        xlb xlbVar = this.a;
        wlb wlbVar = xlbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        bm.m3(wlbVar, z);
        wlb wlbVar2 = xlbVar.n;
        if (i > 0) {
            z2 = true;
        }
        bm.p3(wlbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
