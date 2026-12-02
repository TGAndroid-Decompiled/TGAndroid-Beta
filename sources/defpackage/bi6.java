package defpackage;
public enum bi6 implements hv7 {
    LOG_ENVIRONMENT_UNKNOWN(0),
    LOG_ENVIRONMENT_AUTOPUSH(1),
    LOG_ENVIRONMENT_STAGING(2),
    LOG_ENVIRONMENT_PROD(3);
    
    public final byte a;

    bi6(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
