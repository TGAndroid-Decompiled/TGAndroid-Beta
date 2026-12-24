package defpackage;
public final class kd1 extends pd1 {
    public final ld1 l0;

    public kd1(ld1 ld1Var, int i) {
        super(i);
        this.l0 = ld1Var;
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
