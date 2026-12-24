package defpackage;
public enum oke implements e7f {
    MODE_UNKNOWN(0),
    MODE_ACCURATE(1),
    MODE_FAST(2),
    MODE_SELFIE(3);
    
    public final byte a;

    oke(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + oke.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
