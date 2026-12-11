package defpackage;
public final class udc implements ava {
    public int a;
    public boolean b;
    public final vdc c;

    public udc(vdc vdcVar) {
        this.c = vdcVar;
    }

    @Override
    public final void M(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > am.M(20.0f)) {
                vdc vdcVar = this.c;
                if (!vdcVar.U) {
                    vdcVar.e0.p0 = false;
                    vdcVar.U = true;
                }
            }
        }
    }
}
