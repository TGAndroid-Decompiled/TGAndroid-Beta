package defpackage;
public enum l9e implements bwe {
    MODE_UNKNOWN(0),
    MODE_ACCURATE(1),
    MODE_FAST(2),
    MODE_SELFIE(3);
    
    public final byte a;

    l9e(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + l9e.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
