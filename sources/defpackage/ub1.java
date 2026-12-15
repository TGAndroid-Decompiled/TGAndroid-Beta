package defpackage;
public final class ub1 extends zb1 {
    public final vb1 i0;

    public ub1(vb1 vb1Var, int i) {
        super(i);
        this.i0 = vb1Var;
    }

    @Override
    public final void finishFragment() {
        setFinishing(true);
        this.i0.dismiss();
    }

    @Override
    public final void removeSelfFromStack() {
        this.i0.dismiss();
    }
}
