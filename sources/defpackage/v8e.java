package defpackage;
public enum v8e implements pve {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    v8e(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + v8e.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
