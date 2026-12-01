package defpackage;
public abstract class ul5 extends ybb {
    @Override
    public final void invalidate() {
        if (tl5.c) {
            tl5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (tl5.c) {
            tl5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
