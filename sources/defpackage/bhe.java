package defpackage;
public enum bhe implements t3f {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    bhe(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + bhe.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
