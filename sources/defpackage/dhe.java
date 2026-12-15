package defpackage;
public enum dhe implements t3f {
    MODE_UNKNOWN(0),
    MODE_ACCURATE(1),
    MODE_FAST(2),
    MODE_SELFIE(3);
    
    public final byte a;

    dhe(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + dhe.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
