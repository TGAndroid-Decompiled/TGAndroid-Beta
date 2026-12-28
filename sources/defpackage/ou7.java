package defpackage;
public final class ou7 extends qe3 {
    public final qu7 F;

    public ou7(qu7 qu7Var) {
        this.F = qu7Var;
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
        xa xaVar = this.F.a;
        if (xaVar != null) {
            xaVar.invalidate();
        }
    }

    @Override
    public final void O() {
        xa xaVar = this.F.a;
        if (xaVar != null) {
            xaVar.invalidate();
        }
    }

    @Override
    public final void P(kg9 kg9Var) {
        xa xaVar = this.F.a;
        if (xaVar != null) {
            xaVar.invalidate();
        }
    }

    @Override
    public final void Q() {
        xa xaVar = this.F.a;
        if (xaVar != null) {
            xaVar.invalidate();
        }
    }
}
