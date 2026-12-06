package defpackage;
public enum nee implements d1f {
    MODE_UNKNOWN(0),
    MODE_ACCURATE(1),
    MODE_FAST(2),
    MODE_SELFIE(3);
    
    public final byte a;

    nee(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + nee.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
