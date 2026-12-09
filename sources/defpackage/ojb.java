package defpackage;
public final class ojb implements yn4 {
    public final gkb a;

    public ojb(gkb gkbVar) {
        this.a = gkbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        gkb gkbVar = this.a;
        fkb fkbVar = gkbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        bm.m3(fkbVar, z);
        fkb fkbVar2 = gkbVar.n;
        if (i > 0) {
            z2 = true;
        }
        bm.p3(fkbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
