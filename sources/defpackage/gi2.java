package defpackage;
public final class gi2 extends xj2 {
    public final byte i = 1;

    public gi2(float f, float f2, int i) {
        super(f, f2, i);
    }

    @Override
    public final int getIntrinsicHeight() {
        switch (this.i) {
            case 0:
                return (int) ((this.b * 2.0f) + this.a);
            default:
                return nm.M(26.0f);
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        switch (this.i) {
            case 0:
                return (int) ((this.b * 2.0f) + this.a);
            default:
                return nm.M(26.0f);
        }
    }

    public gi2(int i) {
        super(i);
    }
}
