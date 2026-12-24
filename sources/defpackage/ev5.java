package defpackage;
public abstract class ev5 extends oqb {
    @Override
    public final void invalidate() {
        if (dv5.c) {
            dv5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (dv5.c) {
            dv5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
