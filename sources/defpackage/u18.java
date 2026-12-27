package defpackage;
public final class u18 extends lh3 {
    public final w18 F;

    public u18(w18 w18Var) {
        this.F = w18Var;
    }

    @Override
    public final long K(long j, long j2, long j3) {
        long j4;
        long j5 = 0;
        if (j > 0) {
            j4 = 150;
        } else {
            j4 = 0;
        }
        if (j2 > 0 || j3 > 0) {
            j5 = 150;
        }
        return j4 + j5;
    }

    @Override
    public final long L() {
        return 150L;
    }

    @Override
    public final void M() {
        za zaVar = this.F.a;
        if (zaVar != null) {
            zaVar.invalidate();
        }
    }

    @Override
    public final void O() {
        za zaVar = this.F.a;
        if (zaVar != null) {
            zaVar.invalidate();
        }
    }

    @Override
    public final void P(pp9 pp9Var) {
        za zaVar = this.F.a;
        if (zaVar != null) {
            zaVar.invalidate();
        }
    }

    @Override
    public final void Q() {
        za zaVar = this.F.a;
        if (zaVar != null) {
            zaVar.invalidate();
        }
    }
}
