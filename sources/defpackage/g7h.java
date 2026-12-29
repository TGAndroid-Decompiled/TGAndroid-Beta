package defpackage;
public enum g7h implements wth {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    g7h(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + g7h.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
