package defpackage;
public enum nbe implements lye {
    REASON_UNKNOWN(0),
    REASON_MISSING(1),
    REASON_UPGRADE(2),
    REASON_INVALID(3);
    
    public final byte a;

    nbe(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + nbe.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
