package defpackage;
public abstract class om5 extends scb {
    @Override
    public final void invalidate() {
        if (nm5.c) {
            nm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (nm5.c) {
            nm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
