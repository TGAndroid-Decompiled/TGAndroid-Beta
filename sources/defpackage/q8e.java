package defpackage;
public enum q8e implements pve {
    REASON_UNKNOWN(0),
    REASON_MISSING(1),
    REASON_UPGRADE(2),
    REASON_INVALID(3);
    
    public final byte a;

    q8e(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + q8e.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
