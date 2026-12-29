package defpackage;
public enum rl6 implements e08 {
    LOG_ENVIRONMENT_UNKNOWN(0),
    LOG_ENVIRONMENT_AUTOPUSH(1),
    LOG_ENVIRONMENT_STAGING(2),
    LOG_ENVIRONMENT_PROD(3);
    
    public final byte a;

    rl6(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
