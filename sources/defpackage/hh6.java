package defpackage;
public enum hh6 implements qu7 {
    LOG_ENVIRONMENT_UNKNOWN(0),
    LOG_ENVIRONMENT_AUTOPUSH(1),
    LOG_ENVIRONMENT_STAGING(2),
    LOG_ENVIRONMENT_PROD(3);
    
    public final byte a;

    hh6(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
