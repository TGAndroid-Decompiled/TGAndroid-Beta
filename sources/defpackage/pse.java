package defpackage;
public enum pse implements gff {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    pse(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + pse.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
