package defpackage;
public enum gee implements d1f {
    REASON_UNKNOWN(0),
    REASON_MISSING(1),
    REASON_UPGRADE(2),
    REASON_INVALID(3);
    
    public final byte a;

    gee(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + gee.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
