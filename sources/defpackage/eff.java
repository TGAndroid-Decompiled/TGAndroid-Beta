package defpackage;
public abstract class eff {
    public final byte a = 1;

    public final String toString() {
        switch (this.a) {
            case 1:
                return ((rpf) this).b.toString();
            default:
                return super.toString();
        }
    }
}
