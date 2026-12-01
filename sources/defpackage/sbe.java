package defpackage;
public enum sbe implements lye {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    sbe(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + sbe.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
