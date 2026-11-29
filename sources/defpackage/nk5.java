package defpackage;
public abstract class nk5 extends u9b {
    @Override
    public final void invalidate() {
        if (mk5.c) {
            mk5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (mk5.c) {
            mk5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
