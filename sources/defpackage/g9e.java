package defpackage;
public enum g9e implements bwe {
    RESULT_UNKNOWN(0),
    RESULT_SUCCESS(1),
    RESULT_FAIL(2),
    RESULT_SKIPPED(3);
    
    public final byte a;

    g9e(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + g9e.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
