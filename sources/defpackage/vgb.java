package defpackage;
public final class vgb implements hn4 {
    public final nhb a;

    public vgb(nhb nhbVar) {
        this.a = nhbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        nhb nhbVar = this.a;
        mhb mhbVar = nhbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        ol.k3(mhbVar, z);
        mhb mhbVar2 = nhbVar.n;
        if (i > 0) {
            z2 = true;
        }
        ol.n3(mhbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
