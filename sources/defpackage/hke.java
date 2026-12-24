package defpackage;
public enum hke implements d7f {
    REASON_UNKNOWN(0),
    REASON_MISSING(1),
    REASON_UPGRADE(2),
    REASON_INVALID(3);
    
    public final byte a;

    hke(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + hke.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
