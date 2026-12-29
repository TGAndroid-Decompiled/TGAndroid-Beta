package defpackage;
public final class alb implements ip4 {
    public final rlb a;

    public alb(rlb rlbVar) {
        this.a = rlbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        rlb rlbVar = this.a;
        qlb qlbVar = rlbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        nm.o3(qlbVar, z);
        qlb qlbVar2 = rlbVar.n;
        if (i > 0) {
            z2 = true;
        }
        nm.r3(qlbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
