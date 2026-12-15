package defpackage;
public final class vkb implements lo4 {
    public final nlb a;

    public vkb(nlb nlbVar) {
        this.a = nlbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        nlb nlbVar = this.a;
        mlb mlbVar = nlbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        bm.m3(mlbVar, z);
        mlb mlbVar2 = nlbVar.n;
        if (i > 0) {
            z2 = true;
        }
        bm.p3(mlbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
