package defpackage;
public final class rb1 extends wb1 {
    public final sb1 i0;

    public rb1(sb1 sb1Var, int i) {
        super(i);
        this.i0 = sb1Var;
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
