package defpackage;
public final class mb1 extends rb1 {
    public final nb1 i0;

    public mb1(nb1 nb1Var, int i) {
        super(i);
        this.i0 = nb1Var;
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
