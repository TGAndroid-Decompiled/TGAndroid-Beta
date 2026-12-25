package defpackage;
public final class cub implements kt4 {
    public final uub a;

    public cub(uub uubVar) {
        this.a = uubVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        uub uubVar = this.a;
        tub tubVar = uubVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        cn.n3(tubVar, z);
        tub tubVar2 = uubVar.n;
        if (i > 0) {
            z2 = true;
        }
        cn.q3(tubVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
