package defpackage;
public enum qbe implements hye {
    MODE_UNKNOWN(0),
    MODE_ACCURATE(1),
    MODE_FAST(2),
    MODE_SELFIE(3);
    
    public final byte a;

    qbe(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + qbe.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
