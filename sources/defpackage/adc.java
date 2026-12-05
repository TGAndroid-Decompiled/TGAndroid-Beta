package defpackage;
public final class adc implements aua {
    public int a;
    public boolean b;
    public final bdc c;

    public adc(bdc bdcVar) {
        this.c = bdcVar;
    }

    @Override
    public final void M(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > pl.M(20.0f)) {
                bdc bdcVar = this.c;
                if (!bdcVar.r0) {
                    bdcVar.y0.p0 = false;
                    bdcVar.r0 = true;
                }
            }
        }
    }
}
