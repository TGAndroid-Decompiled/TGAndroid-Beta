package defpackage;
public enum h3h implements cqh {
    REASON_UNKNOWN(0),
    REASON_MISSING(1),
    REASON_UPGRADE(2),
    REASON_INVALID(3);
    
    public final byte a;

    h3h(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + h3h.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
