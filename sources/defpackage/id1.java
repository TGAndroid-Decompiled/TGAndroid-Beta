package defpackage;
public final class id1 extends nd1 {
    public final jd1 l0;

    public id1(jd1 jd1Var, int i) {
        super(i);
        this.l0 = jd1Var;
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
