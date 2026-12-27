package defpackage;
public final class ed1 extends jd1 {
    public final fd1 l0;

    public ed1(fd1 fd1Var, int i) {
        super(i);
        this.l0 = fd1Var;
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
