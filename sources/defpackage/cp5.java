package defpackage;
public abstract class cp5 extends vgb {
    @Override
    public final void invalidate() {
        if (bp5.c) {
            bp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (bp5.c) {
            bp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
