package defpackage;
public enum rce implements jze {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    rce(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + rce.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
