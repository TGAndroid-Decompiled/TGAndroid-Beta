package defpackage;
public final class hlb implements oo4 {
    public final zlb a;

    public hlb(zlb zlbVar) {
        this.a = zlbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        zlb zlbVar = this.a;
        ylb ylbVar = zlbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        bm.m3(ylbVar, z);
        ylb ylbVar2 = zlbVar.n;
        if (i > 0) {
            z2 = true;
        }
        bm.p3(ylbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
