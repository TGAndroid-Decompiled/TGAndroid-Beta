package defpackage;
public abstract class nm5 extends rcb {
    @Override
    public final void invalidate() {
        if (mm5.c) {
            mm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (mm5.c) {
            mm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
