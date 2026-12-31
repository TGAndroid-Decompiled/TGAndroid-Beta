package defpackage;
public enum ueh implements k1i {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    ueh(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + ueh.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
