package defpackage;
public class js2 {
    public static final long b = cy.a.objectFieldOffset(js2.class.getDeclaredField("_handled$volatile"));
    private volatile int _handled$volatile;
    public final Throwable a;

    public js2(Throwable th, boolean z) {
        this.a = th;
        this._handled$volatile = z ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.a + ']';
    }
}
