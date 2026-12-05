package defpackage;
public enum gee implements z0f {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    gee(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + gee.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
