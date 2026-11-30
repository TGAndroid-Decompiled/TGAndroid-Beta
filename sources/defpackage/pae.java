package defpackage;
public enum pae implements ixe {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    pae(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + pae.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
