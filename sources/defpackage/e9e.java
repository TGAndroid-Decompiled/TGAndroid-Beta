package defpackage;
public enum e9e implements bwe {
    REASON_UNKNOWN(0),
    REASON_MISSING(1),
    REASON_UPGRADE(2),
    REASON_INVALID(3);
    
    public final byte a;

    e9e(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + e9e.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
