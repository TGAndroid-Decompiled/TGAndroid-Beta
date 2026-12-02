package defpackage;
public final class gb1 extends lb1 {
    public final hb1 i0;

    public gb1(hb1 hb1Var, int i) {
        super(i);
        this.i0 = hb1Var;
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
