package defpackage;
public enum gfe implements x1f {
    MODE_UNKNOWN(0),
    MODE_ACCURATE(1),
    MODE_FAST(2),
    MODE_SELFIE(3);
    
    public final byte a;

    gfe(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + gfe.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
