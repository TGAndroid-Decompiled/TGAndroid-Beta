package defpackage;
public abstract class qff {
    public final byte a = 1;

    public final String toString() {
        switch (this.a) {
            case 1:
                return ((cqf) this).b.toString();
            default:
                return super.toString();
        }
    }
}
