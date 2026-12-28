package defpackage;
public enum m3h implements cqh {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    m3h(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + m3h.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
