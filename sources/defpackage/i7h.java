package defpackage;
public enum i7h implements wth {
    MODE_UNKNOWN(0),
    MODE_ACCURATE(1),
    MODE_FAST(2),
    MODE_SELFIE(3);
    
    public final byte a;

    i7h(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + i7h.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
