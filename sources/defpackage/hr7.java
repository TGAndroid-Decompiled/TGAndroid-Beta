package defpackage;
public final class hr7 extends RuntimeException {
    public Throwable a;

    @Override
    public final Throwable getCause() {
        return this.a;
    }
}
