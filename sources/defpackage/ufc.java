package defpackage;
public final class ufc implements lwa {
    public int a;
    public boolean b;
    public final vfc c;

    public ufc(vfc vfcVar) {
        this.c = vfcVar;
    }

    @Override
    public final void M(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > bm.M(20.0f)) {
                vfc vfcVar = this.c;
                if (!vfcVar.V) {
                    vfcVar.f0.p0 = false;
                    vfcVar.V = true;
                }
            }
        }
    }
}
