package defpackage;
public enum jbe implements hye {
    REASON_UNKNOWN(0),
    REASON_MISSING(1),
    REASON_UPGRADE(2),
    REASON_INVALID(3);
    
    public final byte a;

    jbe(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + jbe.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
