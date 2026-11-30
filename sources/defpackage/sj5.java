package defpackage;
public abstract class sj5 extends m9b {
    @Override
    public final void invalidate() {
        if (rj5.c) {
            rj5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (rj5.c) {
            rj5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
