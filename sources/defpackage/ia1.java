package defpackage;
public final class ia1 extends na1 {
    public final ja1 i0;

    public ia1(ja1 ja1Var, int i) {
        super(i);
        this.i0 = ja1Var;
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
