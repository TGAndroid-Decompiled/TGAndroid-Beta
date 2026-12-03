package defpackage;
public final class hb1 extends mb1 {
    public final ib1 i0;

    public hb1(ib1 ib1Var, int i) {
        super(i);
        this.i0 = ib1Var;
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
