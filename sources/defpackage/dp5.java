package defpackage;
public abstract class dp5 extends wgb {
    @Override
    public final void invalidate() {
        if (cp5.c) {
            cp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (cp5.c) {
            cp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
