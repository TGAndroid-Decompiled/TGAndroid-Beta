package defpackage;
public final class ua1 extends za1 {
    public final va1 i0;

    public ua1(va1 va1Var, int i) {
        super(i);
        this.i0 = va1Var;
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
