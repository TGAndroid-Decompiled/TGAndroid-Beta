package defpackage;
public enum peh implements k1i {
    REASON_UNKNOWN(0),
    REASON_MISSING(1),
    REASON_UPGRADE(2),
    REASON_INVALID(3);
    
    public final byte a;

    peh(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + peh.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
