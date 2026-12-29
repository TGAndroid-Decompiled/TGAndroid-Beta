package defpackage;
public enum b7h implements wth {
    REASON_UNKNOWN(0),
    REASON_MISSING(1),
    REASON_UPGRADE(2),
    REASON_INVALID(3);
    
    public final byte a;

    b7h(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + b7h.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
