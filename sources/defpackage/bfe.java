package defpackage;
public enum bfe implements x1f {
    RESULT_UNKNOWN(0),
    RESULT_SUCCESS(1),
    RESULT_FAIL(2),
    RESULT_SKIPPED(3);
    
    public final byte a;

    bfe(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + bfe.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
