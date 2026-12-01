package defpackage;
public enum rbe implements kye {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    rbe(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + rbe.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
