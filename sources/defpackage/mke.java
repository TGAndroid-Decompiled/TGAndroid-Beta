package defpackage;
public enum mke implements e7f {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    mke(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + mke.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
