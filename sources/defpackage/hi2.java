package defpackage;
public final class hi2 extends yj2 {
    public final byte i = 1;

    public hi2(float f, float f2, int i) {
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

    public hi2(int i) {
        super(i);
    }
}
