package defpackage;
public enum dhe implements v3f {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    dhe(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + dhe.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
