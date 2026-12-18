package defpackage;
public final class pda extends pg3 {
    public final io3 F;

    public pda(io3 io3Var) {
        this.F = io3Var;
    }

    @Override
    public final void P(co9 co9Var) {
        this.F.invalidate();
    }
}
