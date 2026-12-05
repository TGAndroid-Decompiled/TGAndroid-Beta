package defpackage;
public final class jib implements sn4 {
    public final bjb a;

    public jib(bjb bjbVar) {
        this.a = bjbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        bjb bjbVar = this.a;
        ajb ajbVar = bjbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        pl.l3(ajbVar, z);
        ajb ajbVar2 = bjbVar.n;
        if (i > 0) {
            z2 = true;
        }
        pl.o3(ajbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
