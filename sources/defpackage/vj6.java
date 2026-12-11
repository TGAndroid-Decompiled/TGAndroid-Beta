package defpackage;
public enum vj6 implements qx7 {
    LOG_ENVIRONMENT_UNKNOWN(0),
    LOG_ENVIRONMENT_AUTOPUSH(1),
    LOG_ENVIRONMENT_STAGING(2),
    LOG_ENVIRONMENT_PROD(3);
    
    public final byte a;

    vj6(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
