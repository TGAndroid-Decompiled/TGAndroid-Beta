package defpackage;
public enum jre implements cef {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    jre(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + jre.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
