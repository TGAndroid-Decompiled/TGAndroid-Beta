package defpackage;
public abstract class vhf {
    public final byte a = 1;

    public final String toString() {
        switch (this.a) {
            case 1:
                return ((hsf) this).b.toString();
            default:
                return super.toString();
        }
    }
}
