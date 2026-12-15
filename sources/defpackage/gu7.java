package defpackage;
public final class gu7 extends ve3 {
    public final iu7 F;

    public gu7(iu7 iu7Var) {
        this.F = iu7Var;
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
    public final void P(bh9 bh9Var) {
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
