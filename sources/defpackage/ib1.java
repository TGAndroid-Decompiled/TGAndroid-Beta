package defpackage;
public final class ib1 extends nb1 {
    public final jb1 i0;

    public ib1(jb1 jb1Var, int i) {
        super(i);
        this.i0 = jb1Var;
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
