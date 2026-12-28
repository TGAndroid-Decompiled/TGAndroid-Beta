package defpackage;
public final class fjb implements hp4 {
    public final xjb a;

    public fjb(xjb xjbVar) {
        this.a = xjbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        xjb xjbVar = this.a;
        wjb wjbVar = xjbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        nm.o3(wjbVar, z);
        wjb wjbVar2 = xjbVar.n;
        if (i > 0) {
            z2 = true;
        }
        nm.r3(wjbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
