package defpackage;
public final class kbc implements nsa {
    public int a;
    public boolean b;
    public final lbc c;

    public kbc(lbc lbcVar) {
        this.c = lbcVar;
    }

    @Override
    public final void M(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > ol.M(20.0f)) {
                lbc lbcVar = this.c;
                if (!lbcVar.r0) {
                    lbcVar.y0.p0 = false;
                    lbcVar.r0 = true;
                }
            }
        }
    }
}
