package defpackage;
public final class lc1 extends qc1 {
    public final mc1 l0;

    public lc1(mc1 mc1Var, int i) {
        super(i);
        this.l0 = mc1Var;
    }

    @Override
    public final void finishFragment() {
        setFinishing(true);
        this.l0.dismiss();
    }

    @Override
    public final void removeSelfFromStack() {
        this.l0.dismiss();
    }
}
