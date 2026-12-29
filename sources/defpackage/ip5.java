package defpackage;
public abstract class ip5 extends qgb {
    @Override
    public final void invalidate() {
        if (hp5.c) {
            hp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (hp5.c) {
            hp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
