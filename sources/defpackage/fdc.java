package defpackage;
public final class fdc implements jua {
    public int a;
    public boolean b;
    public final gdc c;

    public fdc(gdc gdcVar) {
        this.c = gdcVar;
    }

    @Override
    public final void M(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > ul.M(20.0f)) {
                gdc gdcVar = this.c;
                if (!gdcVar.U) {
                    gdcVar.e0.p0 = false;
                    gdcVar.U = true;
                }
            }
        }
    }
}
