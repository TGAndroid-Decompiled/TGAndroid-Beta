package defpackage;
public final class bvb implements mt4 {
    public final svb a;

    public bvb(svb svbVar) {
        this.a = svbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        svb svbVar = this.a;
        rvb rvbVar = svbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        cn.n3(rvbVar, z);
        rvb rvbVar2 = svbVar.n;
        if (i > 0) {
            z2 = true;
        }
        cn.q3(rvbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
